#!/usr/bin/env bash
# Builds liblumendvd.so (JNI bridge + static libdvdread/libdvdnav) for:
#   - Android arm64-v8a, armeabi-v7a, x86_64, x86  → app/src/main/jniLibs/<abi>/
#   - the host (linux-x86_64)                       → core/native/linux-x86_64/   (JVM tests)
# Needs: ANDROID_NDK_HOME (r28+, 16 KB pages by default), a JDK, make, curl.
set -euo pipefail
cd "$(dirname "$0")"
HERE=$PWD; ROOT=$(cd .. && pwd)
WORK=${WORK:-/tmp/lumendvd-build}; mkdir -p "$WORK"
NDK=${ANDROID_NDK_HOME:-$(ls -d /opt/android-sdk/ndk/* | sort -V | tail -1)}
TC=$NDK/toolchains/llvm/prebuilt/linux-x86_64
API=26
READ=libdvdread-6.1.3; NAV=libdvdnav-6.1.1
SHA_READ=ce35454997a208cbe50e91232f0e73fb1ac3471965813a13b8730a8f18a15369
SHA_NAV=c191a7475947d323ff7680cf92c0fb1be8237701885f37656c64d04e98d18d48
JDK=${JAVA_HOME:-$(dirname "$(dirname "$(readlink -f "$(command -v javac)")")")}

fetch() { # name dir sha
  [ -f "$WORK/$1.tar.bz2" ] || curl -fsSL --retry 4 --retry-all-errors -o "$WORK/$1.tar.bz2" "https://download.videolan.org/pub/videolan/$2/${1#*-}/$1.tar.bz2"
  echo "$3  $WORK/$1.tar.bz2" | sha256sum -c --quiet
}
fetch $READ libdvdread $SHA_READ
fetch $NAV libdvdnav $SHA_NAV

build() { # target-name configure-host CC AR RANLIB EXTRA_CFLAGS JNI_INC OUTDIR LDFLAGS
  local name=$1 host=$2 cc=$3 ar=$4 ranlib=$5 cflags=$6 jni=$7 out=$8 ldflags=$9
  local P=$WORK/prefix-$name; rm -rf "$WORK/src-$name" "$P"; mkdir -p "$WORK/src-$name" "$P"
  for lib in $READ $NAV; do
    tar xjf "$WORK/$lib.tar.bz2" -C "$WORK/src-$name"
    (cd "$WORK/src-$name/$lib" && CC="$cc" AR="$ar" RANLIB="$ranlib" CFLAGS="-O2 -fPIC $cflags" \
      PKG_CONFIG_PATH="$P/lib/pkgconfig" PKG_CONFIG_LIBDIR="$P/lib/pkgconfig" \
      ./configure --quiet ${host:+--host=$host} --prefix="$P" --disable-shared --enable-static --with-pic \
                  --without-libdvdcss >/dev/null && make -s -j"$(nproc)" >/dev/null && make -s install >/dev/null)
  done
  mkdir -p "$out"
  $cc -shared -fPIC -O2 $cflags -I"$P/include" $jni "$HERE/lumendvd.c" "$P/lib/libdvdnav.a" "$P/lib/libdvdread.a" \
      -Wl,--gc-sections -Wl,--exclude-libs,ALL $ldflags -o "$out/liblumendvd.so"
  echo "built $out/liblumendvd.so ($(stat -c%s "$out/liblumendvd.so") bytes)"
}

if [ "${1:-all}" != android ]; then
  build host "" gcc ar ranlib "" "-I$JDK/include -I$JDK/include/linux" "$ROOT/core/native/linux-x86_64" "-s"
fi
if [ "${1:-all}" != host ]; then
  for spec in "arm64-v8a aarch64-linux-android aarch64-linux-android" \
              "armeabi-v7a arm-linux-androideabi armv7a-linux-androideabi" \
              "x86_64 x86_64-linux-android x86_64-linux-android" \
              "x86 i686-linux-android i686-linux-android"; do
    set -- $spec
    build "$1" "$2" "$TC/bin/$3$API-clang" "$TC/bin/llvm-ar" "$TC/bin/llvm-ranlib" "" "" \
          "$ROOT/app/src/main/jniLibs/$1" "-Wl,-z,max-page-size=16384 -s"
  done
fi
