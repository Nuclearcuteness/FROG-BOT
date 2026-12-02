package p054G1;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p304j$.util.DesugarTimeZone;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: G1.g */
/* loaded from: classes.dex */
public final class C1191g {

    /* renamed from: A */
    public static final byte[] f4036A;

    /* renamed from: B */
    public static final String[] f4037B;

    /* renamed from: C */
    public static final int[] f4038C;

    /* renamed from: D */
    public static final byte[] f4039D;

    /* renamed from: E */
    public static final C1188d f4040E;

    /* renamed from: F */
    public static final C1188d[][] f4041F;

    /* renamed from: G */
    public static final C1188d[] f4042G;

    /* renamed from: H */
    public static final HashMap[] f4043H;

    /* renamed from: I */
    public static final HashMap[] f4044I;

    /* renamed from: J */
    public static final HashSet f4045J;

    /* renamed from: K */
    public static final HashMap f4046K;

    /* renamed from: L */
    public static final Charset f4047L;

    /* renamed from: M */
    public static final byte[] f4048M;

    /* renamed from: N */
    public static final byte[] f4049N;

    /* renamed from: l */
    public static final boolean f4050l = Log.isLoggable("ExifInterface", 3);

    /* renamed from: m */
    public static final int[] f4051m;

    /* renamed from: n */
    public static final int[] f4052n;

    /* renamed from: o */
    public static final byte[] f4053o;

    /* renamed from: p */
    public static final byte[] f4054p;

    /* renamed from: q */
    public static final byte[] f4055q;

    /* renamed from: r */
    public static final byte[] f4056r;

    /* renamed from: s */
    public static final byte[] f4057s;

    /* renamed from: t */
    public static final byte[] f4058t;

    /* renamed from: u */
    public static final byte[] f4059u;

    /* renamed from: v */
    public static final byte[] f4060v;

    /* renamed from: w */
    public static final byte[] f4061w;

    /* renamed from: x */
    public static final byte[] f4062x;

    /* renamed from: y */
    public static final byte[] f4063y;

    /* renamed from: z */
    public static final byte[] f4064z;

    /* renamed from: a */
    public final FileDescriptor f4065a;

    /* renamed from: b */
    public final AssetManager.AssetInputStream f4066b;

    /* renamed from: c */
    public int f4067c;

    /* renamed from: d */
    public final HashMap[] f4068d;

    /* renamed from: e */
    public final HashSet f4069e;

    /* renamed from: f */
    public ByteOrder f4070f;

    /* renamed from: g */
    public boolean f4071g;

    /* renamed from: h */
    public int f4072h;

    /* renamed from: i */
    public int f4073i;

    /* renamed from: j */
    public int f4074j;

    /* renamed from: k */
    public int f4075k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f4051m = new int[]{8, 8, 8};
        f4052n = new int[]{8};
        f4053o = new byte[]{-1, -40, -1};
        f4054p = new byte[]{102, 116, 121, 112};
        f4055q = new byte[]{109, 105, 102, 49};
        f4056r = new byte[]{104, 101, 105, 99};
        f4057s = new byte[]{79, 76, 89, 77, 80, 0};
        f4058t = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f4059u = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f4060v = new byte[]{101, 88, 73, 102};
        f4061w = new byte[]{73, 72, 68, 82};
        f4062x = new byte[]{73, 69, 78, 68};
        f4063y = new byte[]{82, 73, 70, 70};
        f4064z = new byte[]{87, 69, 66, 80};
        f4036A = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f4037B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f4038C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f4039D = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C1188d[] c1188dArr = {new C1188d(254, 4, "NewSubfileType"), new C1188d(255, 4, "SubfileType"), new C1188d(256, 3, 4, "ImageWidth"), new C1188d(Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY, 3, 4, "ImageLength"), new C1188d(Secp256k1CFunctions.SECP256K1_EC_COMPRESSED, 3, "BitsPerSample"), new C1188d(259, 3, "Compression"), new C1188d(262, 3, "PhotometricInterpretation"), new C1188d(270, 2, "ImageDescription"), new C1188d(271, 2, "Make"), new C1188d(272, 2, "Model"), new C1188d(273, 3, 4, "StripOffsets"), new C1188d(274, 3, "Orientation"), new C1188d(277, 3, "SamplesPerPixel"), new C1188d(278, 3, 4, "RowsPerStrip"), new C1188d(279, 3, 4, "StripByteCounts"), new C1188d(282, 5, "XResolution"), new C1188d(283, 5, "YResolution"), new C1188d(284, 3, "PlanarConfiguration"), new C1188d(296, 3, "ResolutionUnit"), new C1188d(301, 3, "TransferFunction"), new C1188d(305, 2, "Software"), new C1188d(306, 2, "DateTime"), new C1188d(315, 2, "Artist"), new C1188d(318, 5, "WhitePoint"), new C1188d(319, 5, "PrimaryChromaticities"), new C1188d(330, 4, "SubIFDPointer"), new C1188d(Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN, 4, "JPEGInterchangeFormat"), new C1188d(514, 4, "JPEGInterchangeFormatLength"), new C1188d(529, 5, "YCbCrCoefficients"), new C1188d(530, 3, "YCbCrSubSampling"), new C1188d(531, 3, "YCbCrPositioning"), new C1188d(532, 5, "ReferenceBlackWhite"), new C1188d(33432, 2, "Copyright"), new C1188d(34665, 4, "ExifIFDPointer"), new C1188d(34853, 4, "GPSInfoIFDPointer"), new C1188d(4, 4, "SensorTopBorder"), new C1188d(5, 4, "SensorLeftBorder"), new C1188d(6, 4, "SensorBottomBorder"), new C1188d(7, 4, "SensorRightBorder"), new C1188d(23, 3, "ISO"), new C1188d(46, 7, "JpgFromRaw"), new C1188d(700, 1, "Xmp")};
        C1188d[] c1188dArr2 = {new C1188d(33434, 5, "ExposureTime"), new C1188d(33437, 5, "FNumber"), new C1188d(34850, 3, "ExposureProgram"), new C1188d(34852, 2, "SpectralSensitivity"), new C1188d(34855, 3, "PhotographicSensitivity"), new C1188d(34856, 7, "OECF"), new C1188d(34864, 3, "SensitivityType"), new C1188d(34865, 4, "StandardOutputSensitivity"), new C1188d(34866, 4, "RecommendedExposureIndex"), new C1188d(34867, 4, "ISOSpeed"), new C1188d(34868, 4, "ISOSpeedLatitudeyyy"), new C1188d(34869, 4, "ISOSpeedLatitudezzz"), new C1188d(36864, 2, "ExifVersion"), new C1188d(36867, 2, "DateTimeOriginal"), new C1188d(36868, 2, "DateTimeDigitized"), new C1188d(36880, 2, "OffsetTime"), new C1188d(36881, 2, "OffsetTimeOriginal"), new C1188d(36882, 2, "OffsetTimeDigitized"), new C1188d(37121, 7, "ComponentsConfiguration"), new C1188d(37122, 5, "CompressedBitsPerPixel"), new C1188d(37377, 10, "ShutterSpeedValue"), new C1188d(37378, 5, "ApertureValue"), new C1188d(37379, 10, "BrightnessValue"), new C1188d(37380, 10, "ExposureBiasValue"), new C1188d(37381, 5, "MaxApertureValue"), new C1188d(37382, 5, "SubjectDistance"), new C1188d(37383, 3, "MeteringMode"), new C1188d(37384, 3, "LightSource"), new C1188d(37385, 3, "Flash"), new C1188d(37386, 5, "FocalLength"), new C1188d(37396, 3, "SubjectArea"), new C1188d(37500, 7, "MakerNote"), new C1188d(37510, 7, "UserComment"), new C1188d(37520, 2, "SubSecTime"), new C1188d(37521, 2, "SubSecTimeOriginal"), new C1188d(37522, 2, "SubSecTimeDigitized"), new C1188d(40960, 7, "FlashpixVersion"), new C1188d(40961, 3, "ColorSpace"), new C1188d(40962, 3, 4, "PixelXDimension"), new C1188d(40963, 3, 4, "PixelYDimension"), new C1188d(40964, 2, "RelatedSoundFile"), new C1188d(40965, 4, "InteroperabilityIFDPointer"), new C1188d(41483, 5, "FlashEnergy"), new C1188d(41484, 7, "SpatialFrequencyResponse"), new C1188d(41486, 5, "FocalPlaneXResolution"), new C1188d(41487, 5, "FocalPlaneYResolution"), new C1188d(41488, 3, "FocalPlaneResolutionUnit"), new C1188d(41492, 3, "SubjectLocation"), new C1188d(41493, 5, "ExposureIndex"), new C1188d(41495, 3, "SensingMethod"), new C1188d(41728, 7, "FileSource"), new C1188d(41729, 7, "SceneType"), new C1188d(41730, 7, "CFAPattern"), new C1188d(41985, 3, "CustomRendered"), new C1188d(41986, 3, "ExposureMode"), new C1188d(41987, 3, "WhiteBalance"), new C1188d(41988, 5, "DigitalZoomRatio"), new C1188d(41989, 3, "FocalLengthIn35mmFilm"), new C1188d(41990, 3, "SceneCaptureType"), new C1188d(41991, 3, "GainControl"), new C1188d(41992, 3, "Contrast"), new C1188d(41993, 3, "Saturation"), new C1188d(41994, 3, "Sharpness"), new C1188d(41995, 7, "DeviceSettingDescription"), new C1188d(41996, 3, "SubjectDistanceRange"), new C1188d(42016, 2, "ImageUniqueID"), new C1188d(42032, 2, "CameraOwnerName"), new C1188d(42033, 2, "BodySerialNumber"), new C1188d(42034, 5, "LensSpecification"), new C1188d(42035, 2, "LensMake"), new C1188d(42036, 2, "LensModel"), new C1188d(42240, 5, "Gamma"), new C1188d(50706, 1, "DNGVersion"), new C1188d(50720, 3, 4, "DefaultCropSize")};
        C1188d[] c1188dArr3 = {new C1188d(0, 1, "GPSVersionID"), new C1188d(1, 2, "GPSLatitudeRef"), new C1188d(2, 5, 10, "GPSLatitude"), new C1188d(3, 2, "GPSLongitudeRef"), new C1188d(4, 5, 10, "GPSLongitude"), new C1188d(5, 1, "GPSAltitudeRef"), new C1188d(6, 5, "GPSAltitude"), new C1188d(7, 5, "GPSTimeStamp"), new C1188d(8, 2, "GPSSatellites"), new C1188d(9, 2, "GPSStatus"), new C1188d(10, 2, "GPSMeasureMode"), new C1188d(11, 5, "GPSDOP"), new C1188d(12, 2, "GPSSpeedRef"), new C1188d(13, 5, "GPSSpeed"), new C1188d(14, 2, "GPSTrackRef"), new C1188d(15, 5, "GPSTrack"), new C1188d(16, 2, "GPSImgDirectionRef"), new C1188d(17, 5, "GPSImgDirection"), new C1188d(18, 2, "GPSMapDatum"), new C1188d(19, 2, "GPSDestLatitudeRef"), new C1188d(20, 5, "GPSDestLatitude"), new C1188d(21, 2, "GPSDestLongitudeRef"), new C1188d(22, 5, "GPSDestLongitude"), new C1188d(23, 2, "GPSDestBearingRef"), new C1188d(24, 5, "GPSDestBearing"), new C1188d(25, 2, "GPSDestDistanceRef"), new C1188d(26, 5, "GPSDestDistance"), new C1188d(27, 7, "GPSProcessingMethod"), new C1188d(28, 7, "GPSAreaInformation"), new C1188d(29, 2, "GPSDateStamp"), new C1188d(30, 3, "GPSDifferential"), new C1188d(31, 5, "GPSHPositioningError")};
        C1188d[] c1188dArr4 = {new C1188d(1, 2, "InteroperabilityIndex")};
        C1188d[] c1188dArr5 = {new C1188d(254, 4, "NewSubfileType"), new C1188d(255, 4, "SubfileType"), new C1188d(256, 3, 4, "ThumbnailImageWidth"), new C1188d(Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY, 3, 4, "ThumbnailImageLength"), new C1188d(Secp256k1CFunctions.SECP256K1_EC_COMPRESSED, 3, "BitsPerSample"), new C1188d(259, 3, "Compression"), new C1188d(262, 3, "PhotometricInterpretation"), new C1188d(270, 2, "ImageDescription"), new C1188d(271, 2, "Make"), new C1188d(272, 2, "Model"), new C1188d(273, 3, 4, "StripOffsets"), new C1188d(274, 3, "ThumbnailOrientation"), new C1188d(277, 3, "SamplesPerPixel"), new C1188d(278, 3, 4, "RowsPerStrip"), new C1188d(279, 3, 4, "StripByteCounts"), new C1188d(282, 5, "XResolution"), new C1188d(283, 5, "YResolution"), new C1188d(284, 3, "PlanarConfiguration"), new C1188d(296, 3, "ResolutionUnit"), new C1188d(301, 3, "TransferFunction"), new C1188d(305, 2, "Software"), new C1188d(306, 2, "DateTime"), new C1188d(315, 2, "Artist"), new C1188d(318, 5, "WhitePoint"), new C1188d(319, 5, "PrimaryChromaticities"), new C1188d(330, 4, "SubIFDPointer"), new C1188d(Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN, 4, "JPEGInterchangeFormat"), new C1188d(514, 4, "JPEGInterchangeFormatLength"), new C1188d(529, 5, "YCbCrCoefficients"), new C1188d(530, 3, "YCbCrSubSampling"), new C1188d(531, 3, "YCbCrPositioning"), new C1188d(532, 5, "ReferenceBlackWhite"), new C1188d(33432, 2, "Copyright"), new C1188d(34665, 4, "ExifIFDPointer"), new C1188d(34853, 4, "GPSInfoIFDPointer"), new C1188d(50706, 1, "DNGVersion"), new C1188d(50720, 3, 4, "DefaultCropSize")};
        f4040E = new C1188d(273, 3, "StripOffsets");
        f4041F = new C1188d[][]{c1188dArr, c1188dArr2, c1188dArr3, c1188dArr4, c1188dArr5, c1188dArr, new C1188d[]{new C1188d(256, 7, "ThumbnailImage"), new C1188d(8224, 4, "CameraSettingsIFDPointer"), new C1188d(8256, 4, "ImageProcessingIFDPointer")}, new C1188d[]{new C1188d(Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY, 4, "PreviewImageStart"), new C1188d(Secp256k1CFunctions.SECP256K1_EC_COMPRESSED, 4, "PreviewImageLength")}, new C1188d[]{new C1188d(4371, 3, "AspectFrame")}, new C1188d[]{new C1188d(55, 3, "ColorSpace")}};
        f4042G = new C1188d[]{new C1188d(330, 4, "SubIFDPointer"), new C1188d(34665, 4, "ExifIFDPointer"), new C1188d(34853, 4, "GPSInfoIFDPointer"), new C1188d(40965, 4, "InteroperabilityIFDPointer"), new C1188d(8224, 1, "CameraSettingsIFDPointer"), new C1188d(8256, 1, "ImageProcessingIFDPointer")};
        f4043H = new HashMap[10];
        f4044I = new HashMap[10];
        f4045J = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f4046K = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f4047L = forName;
        f4048M = "Exif\u0000\u0000".getBytes(forName);
        f4049N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i8 = 0;
        while (true) {
            C1188d[][] c1188dArr6 = f4041F;
            if (i8 >= c1188dArr6.length) {
                HashMap hashMap = f4046K;
                C1188d[] c1188dArr7 = f4042G;
                hashMap.put(Integer.valueOf(c1188dArr7[0].f4030a), 5);
                hashMap.put(Integer.valueOf(c1188dArr7[1].f4030a), 1);
                hashMap.put(Integer.valueOf(c1188dArr7[2].f4030a), 2);
                hashMap.put(Integer.valueOf(c1188dArr7[3].f4030a), 3);
                hashMap.put(Integer.valueOf(c1188dArr7[4].f4030a), 7);
                hashMap.put(Integer.valueOf(c1188dArr7[5].f4030a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f4043H[i8] = new HashMap();
            f4044I[i8] = new HashMap();
            for (C1188d c1188d : c1188dArr6[i8]) {
                f4043H[i8].put(Integer.valueOf(c1188d.f4030a), c1188d);
                f4044I[i8].put(c1188d.f4031b, c1188d);
            }
            i8++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ee A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9 A[Catch: all -> 0x005f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005f, blocks: (B:6:0x0050, B:8:0x0053, B:10:0x0068, B:16:0x0085, B:18:0x0090, B:19:0x00a6, B:28:0x0097, B:31:0x009f, B:32:0x00a3, B:33:0x00b0, B:35:0x00b9, B:37:0x00bf, B:39:0x00c5, B:41:0x00cb, B:51:0x00d9), top: B:5:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1191g(InputStream inputStream) {
        C1188d[][] c1188dArr = f4041F;
        this.f4068d = new HashMap[c1188dArr.length];
        this.f4069e = new HashSet(c1188dArr.length);
        this.f4070f = ByteOrder.BIG_ENDIAN;
        boolean z8 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z9 = f4050l;
        if (z8) {
            this.f4066b = (AssetManager.AssetInputStream) inputStream;
            this.f4065a = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                try {
                    AbstractC1192h.m2429c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    this.f4066b = null;
                    this.f4065a = fileInputStream.getFD();
                } catch (Exception unused) {
                    if (z9) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                }
            }
            this.f4066b = null;
            this.f4065a = null;
        }
        for (int i8 = 0; i8 < c1188dArr.length; i8++) {
            try {
                try {
                    this.f4068d[i8] = new HashMap();
                } catch (Throwable th) {
                    m2404a();
                    if (z9) {
                        m2419p();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                if (z9) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m2404a();
                if (!z9) {
                    return;
                }
                m2419p();
            } catch (UnsupportedOperationException e8) {
                e = e8;
                if (z9) {
                }
                m2404a();
                if (!z9) {
                }
                m2419p();
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int m2409f = m2409f(bufferedInputStream);
        this.f4067c = m2409f;
        if (m2409f != 4 && m2409f != 9 && m2409f != 13 && m2409f != 14) {
            C1190f c1190f = new C1190f(bufferedInputStream);
            int i9 = this.f4067c;
            if (i9 == 12) {
                m2407d(c1190f);
            } else if (i9 == 7) {
                m2410g(c1190f);
            } else if (i9 == 10) {
                m2414k(c1190f);
            } else {
                m2413j(c1190f);
            }
            c1190f.m2402c(this.f4072h);
            m2423u(c1190f);
            m2404a();
            if (!z9) {
                return;
            }
            m2419p();
        }
        C1186b c1186b = new C1186b(bufferedInputStream);
        int i10 = this.f4067c;
        if (i10 == 4) {
            m2408e(c1186b, 0, 0);
        } else if (i10 == 13) {
            m2411h(c1186b);
        } else if (i10 == 9) {
            m2412i(c1186b);
        } else if (i10 == 14) {
            m2415l(c1186b);
        }
        m2404a();
        if (!z9) {
        }
        m2419p();
    }

    /* renamed from: q */
    public static ByteOrder m2403q(C1186b c1186b) {
        short readShort = c1186b.readShort();
        boolean z8 = f4050l;
        if (readShort == 18761) {
            if (z8) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (z8) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* renamed from: a */
    public final void m2404a() {
        String m2405b = m2405b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f4068d;
        if (m2405b != null && m2405b("DateTime") == null) {
            HashMap hashMap = hashMapArr[0];
            byte[] bytes = m2405b.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(f4047L);
            hashMap.put("DateTime", new C1187c(bytes, 2, bytes.length));
        }
        if (m2405b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C1187c.m2394a(0L, this.f4070f));
        }
        if (m2405b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C1187c.m2394a(0L, this.f4070f));
        }
        if (m2405b("Orientation") == null) {
            hashMapArr[0].put("Orientation", C1187c.m2394a(0L, this.f4070f));
        }
        if (m2405b("LightSource") == null) {
            hashMapArr[1].put("LightSource", C1187c.m2394a(0L, this.f4070f));
        }
    }

    /* renamed from: b */
    public final String m2405b(String str) {
        C1187c m2406c = m2406c(str);
        if (m2406c != null) {
            if (!f4045J.contains(str)) {
                return m2406c.m2399f(this.f4070f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i8 = m2406c.f4026a;
                if (i8 != 5 && i8 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i8);
                    return null;
                }
                C1189e[] c1189eArr = (C1189e[]) m2406c.m2400g(this.f4070f);
                if (c1189eArr == null || c1189eArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c1189eArr));
                    return null;
                }
                C1189e c1189e = c1189eArr[0];
                Integer valueOf = Integer.valueOf((int) (c1189e.f4034a / c1189e.f4035b));
                C1189e c1189e2 = c1189eArr[1];
                Integer valueOf2 = Integer.valueOf((int) (c1189e2.f4034a / c1189e2.f4035b));
                C1189e c1189e3 = c1189eArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (c1189e3.f4034a / c1189e3.f4035b)));
            }
            try {
                return Double.toString(m2406c.m2397d(this.f4070f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    public final C1187c m2406c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f4050l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i8 = 0; i8 < f4041F.length; i8++) {
            C1187c c1187c = (C1187c) this.f4068d[i8].get(str);
            if (c1187c != null) {
                return c1187c;
            }
        }
        return null;
    }

    /* renamed from: d */
    public final void m2407d(C1190f c1190f) {
        String str;
        String str2;
        String str3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                AbstractC1193i.m2430a(mediaMetadataRetriever, new C1185a(c1190f));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str2 = mediaMetadataRetriever.extractMetadata(30);
                    str3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str2 = mediaMetadataRetriever.extractMetadata(19);
                    str3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                HashMap[] hashMapArr = this.f4068d;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", C1187c.m2396c(Integer.parseInt(str), this.f4070f));
                }
                if (str2 != null) {
                    hashMapArr[0].put("ImageLength", C1187c.m2396c(Integer.parseInt(str2), this.f4070f));
                }
                if (str3 != null) {
                    int parseInt = Integer.parseInt(str3);
                    hashMapArr[0].put("Orientation", C1187c.m2396c(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f4070f));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c1190f.m2402c(parseInt2);
                    byte[] bArr = new byte[6];
                    c1190f.readFully(bArr);
                    int i8 = parseInt2 + 6;
                    int i9 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, f4048M)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i9];
                    c1190f.readFully(bArr2);
                    this.f4072h = i8;
                    m2420r(0, bArr2);
                }
                if (f4050l) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str2 + ", rotation " + str3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0183 A[LOOP:0: B:9:0x0034->B:32:0x0183, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[FALL_THROUGH] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2408e(C1186b c1186b, int i8, int i9) {
        boolean z8 = f4050l;
        if (z8) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c1186b);
        }
        c1186b.f4023o = ByteOrder.BIG_ENDIAN;
        byte readByte = c1186b.readByte();
        byte b8 = -1;
        if (readByte != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        if (c1186b.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i10 = 2;
        int i11 = 2;
        while (true) {
            byte readByte2 = c1186b.readByte();
            if (readByte2 != b8) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
            }
            byte readByte3 = c1186b.readByte();
            if (z8) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(readByte3 & 255));
            }
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c1186b.readUnsignedShort();
                int i12 = readUnsignedShort - 2;
                int i13 = i11 + 4;
                if (z8) {
                    Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(readByte3 & 255) + " (length: " + readUnsignedShort + ")");
                }
                if (i12 < 0) {
                    throw new IOException("Invalid length");
                }
                HashMap[] hashMapArr = this.f4068d;
                char c6 = 0;
                if (readByte3 == -31) {
                    byte[] bArr = new byte[i12];
                    c1186b.readFully(bArr);
                    int i14 = i13 + i12;
                    byte[] bArr2 = f4048M;
                    if (bArr2 != null && i12 >= bArr2.length) {
                        int i15 = 0;
                        while (i15 < bArr2.length) {
                            if (bArr[i15] == bArr2[i15]) {
                                i15++;
                                c6 = 0;
                            }
                        }
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr2.length, i12);
                        this.f4072h = i8 + i13 + bArr2.length;
                        m2420r(i9, copyOfRange);
                        m2423u(new C1186b(copyOfRange));
                        i13 = i14;
                    }
                    byte[] bArr3 = f4049N;
                    if (bArr3 != null && i12 >= bArr3.length) {
                        int i16 = 0;
                        while (true) {
                            if (i16 >= bArr3.length) {
                                int length = i13 + bArr3.length;
                                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr3.length, i12);
                                if (m2405b("Xmp") == null) {
                                    hashMapArr[c6].put("Xmp", new C1187c(length, copyOfRange2, 1, copyOfRange2.length));
                                }
                            } else if (bArr[i16] == bArr3[i16]) {
                                i16++;
                            }
                        }
                    }
                    i13 = i14;
                } else if (readByte3 != -2) {
                    switch (readByte3) {
                        default:
                            switch (readByte3) {
                                default:
                                    switch (readByte3) {
                                        default:
                                            switch (readByte3) {
                                            }
                                        case -55:
                                        case -54:
                                        case -53:
                                            c1186b.m2393b(1);
                                            hashMapArr[i9].put(i9 != 4 ? "ImageLength" : "ThumbnailImageLength", C1187c.m2394a(c1186b.readUnsignedShort(), this.f4070f));
                                            hashMapArr[i9].put(i9 != 4 ? "ImageWidth" : "ThumbnailImageWidth", C1187c.m2394a(c1186b.readUnsignedShort(), this.f4070f));
                                            i12 = readUnsignedShort - 7;
                                            break;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    break;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                    }
                    if (i12 >= 0) {
                        throw new IOException("Invalid length");
                    }
                    c1186b.m2393b(i12);
                    i11 = i13 + i12;
                    i10 = 2;
                    b8 = -1;
                } else {
                    byte[] bArr4 = new byte[i12];
                    c1186b.readFully(bArr4);
                    if (m2405b("UserComment") == null) {
                        HashMap hashMap = hashMapArr[1];
                        Charset charset = f4047L;
                        byte[] bytes = new String(bArr4, charset).concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(charset);
                        hashMap.put("UserComment", new C1187c(bytes, i10, bytes.length));
                    }
                }
                i12 = 0;
                if (i12 >= 0) {
                }
            }
        }
        c1186b.f4023o = this.f4070f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:14|15|(4:16|17|18|19)|(16:106|(2:108|109)(1:152)|111|112|(1:114)|115|(4:118|119|(7:123|124|125|(3:127|(1:129)(2:138|(1:140))|(3:132|133|134))(1:141)|136|120|121)|144)|117|22|23|24|25|26|(1:92)(1:30)|31|(1:33)(8:35|36|37|38|39|(1:41)(1:78)|42|(1:44)(3:45|(2:46|(2:48|(2:51|52)(1:50))(2:76|77))|(1:54)(4:55|(2:56|(2:58|(1:61)(1:60))(3:66|67|(2:68|(2:70|(1:73)(1:72))(2:74|75))))|62|(1:64)(1:65)))))|21|22|23|24|25|26|(1:28)|92|31|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x00f7, code lost:
    
        if (r6 != null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00f9, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00fc, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00f4, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00f2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0061, code lost:
    
        if (r9 < 16) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x00c9, code lost:
    
        if (r8 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00fd, code lost:
    
        if (r2 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00ff, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0102, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ed, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00ee, code lost:
    
        r6 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013e  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m2409f(BufferedInputStream bufferedInputStream) {
        int i8;
        C1186b c1186b;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        long readInt;
        byte[] bArr;
        long j8;
        bufferedInputStream.mark(5000);
        byte[] bArr2 = new byte[5000];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i9 = 0;
        while (true) {
            byte[] bArr3 = f4053o;
            if (i9 >= bArr3.length) {
                return 4;
            }
            if (bArr2[i9] != bArr3[i9]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i10 = 0; i10 < bytes.length; i10++) {
                    if (bArr2[i10] != bytes[i10]) {
                        C1186b c1186b2 = null;
                        try {
                            c1186b = new C1186b(bArr2);
                            try {
                                try {
                                    readInt = c1186b.readInt();
                                    bArr = new byte[4];
                                    c1186b.readFully(bArr);
                                } catch (Exception e3) {
                                    e = e3;
                                    i8 = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                c1186b2 = c1186b;
                                if (c1186b2 != null) {
                                    c1186b2.close();
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            i8 = 0;
                            c1186b = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (Arrays.equals(bArr, f4054p)) {
                            if (readInt == 1) {
                                readInt = c1186b.readLong();
                                j8 = 16;
                            } else {
                                j8 = 8;
                            }
                            i8 = 0;
                            long j9 = 5000;
                            if (readInt > j9) {
                                readInt = j9;
                            }
                            long j10 = readInt - j8;
                            if (j10 >= 8) {
                                try {
                                    byte[] bArr4 = new byte[4];
                                    boolean z12 = false;
                                    boolean z13 = false;
                                    for (long j11 = 0; j11 < j10 / 4; j11++) {
                                        try {
                                            c1186b.readFully(bArr4);
                                            if (j11 != 1) {
                                                if (Arrays.equals(bArr4, f4055q)) {
                                                    z12 = true;
                                                } else if (Arrays.equals(bArr4, f4056r)) {
                                                    z13 = true;
                                                }
                                                if (z12 && z13) {
                                                    c1186b.close();
                                                    return 12;
                                                }
                                            }
                                        } catch (EOFException unused) {
                                        }
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    if (f4050l) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                }
                            }
                            c1186b.close();
                            C1186b c1186b3 = new C1186b(bArr2);
                            ByteOrder m2403q = m2403q(c1186b3);
                            this.f4070f = m2403q;
                            c1186b3.f4023o = m2403q;
                            short readShort = c1186b3.readShort();
                            z8 = readShort != 20306 || readShort == 21330;
                            c1186b3.close();
                            if (z8) {
                                return 7;
                            }
                            try {
                                C1186b c1186b4 = new C1186b(bArr2);
                                try {
                                    ByteOrder m2403q2 = m2403q(c1186b4);
                                    this.f4070f = m2403q2;
                                    c1186b4.f4023o = m2403q2;
                                    z9 = c1186b4.readShort() == 85;
                                    c1186b4.close();
                                } catch (Exception unused2) {
                                    c1186b2 = c1186b4;
                                    if (c1186b2 != null) {
                                        c1186b2.close();
                                    }
                                    z9 = false;
                                    if (!z9) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c1186b2 = c1186b4;
                                    if (c1186b2 != null) {
                                        c1186b2.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused3) {
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            if (!z9) {
                                return 10;
                            }
                            int i11 = 0;
                            while (true) {
                                byte[] bArr5 = f4059u;
                                if (i11 >= bArr5.length) {
                                    z10 = true;
                                    break;
                                }
                                if (bArr2[i11] != bArr5[i11]) {
                                    z10 = false;
                                    break;
                                }
                                i11++;
                            }
                            if (z10) {
                                return 13;
                            }
                            int i12 = 0;
                            while (true) {
                                byte[] bArr6 = f4063y;
                                if (i12 >= bArr6.length) {
                                    int i13 = 0;
                                    while (true) {
                                        byte[] bArr7 = f4064z;
                                        if (i13 >= bArr7.length) {
                                            z11 = true;
                                            break;
                                        }
                                        if (bArr2[bArr6.length + i13 + 4] != bArr7[i13]) {
                                            break;
                                        }
                                        i13++;
                                    }
                                } else {
                                    if (bArr2[i12] != bArr6[i12]) {
                                        break;
                                    }
                                    i12++;
                                }
                            }
                            z11 = false;
                            if (z11) {
                                return 14;
                            }
                            return i8;
                        }
                        c1186b.close();
                        i8 = 0;
                        C1186b c1186b32 = new C1186b(bArr2);
                        ByteOrder m2403q3 = m2403q(c1186b32);
                        this.f4070f = m2403q3;
                        c1186b32.f4023o = m2403q3;
                        short readShort2 = c1186b32.readShort();
                        if (readShort2 != 20306) {
                        }
                        c1186b32.close();
                        if (z8) {
                        }
                    }
                }
                return 9;
            }
            i9++;
        }
    }

    /* renamed from: g */
    public final void m2410g(C1190f c1190f) {
        int i8;
        int i9;
        m2413j(c1190f);
        HashMap[] hashMapArr = this.f4068d;
        C1187c c1187c = (C1187c) hashMapArr[1].get("MakerNote");
        if (c1187c != null) {
            C1190f c1190f2 = new C1190f(c1187c.f4029d);
            c1190f2.f4023o = this.f4070f;
            byte[] bArr = f4057s;
            byte[] bArr2 = new byte[bArr.length];
            c1190f2.readFully(bArr2);
            c1190f2.m2402c(0L);
            byte[] bArr3 = f4058t;
            byte[] bArr4 = new byte[bArr3.length];
            c1190f2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c1190f2.m2402c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c1190f2.m2402c(12L);
            }
            m2421s(c1190f2, 6);
            C1187c c1187c2 = (C1187c) hashMapArr[7].get("PreviewImageStart");
            C1187c c1187c3 = (C1187c) hashMapArr[7].get("PreviewImageLength");
            if (c1187c2 != null && c1187c3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", c1187c2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", c1187c3);
            }
            C1187c c1187c4 = (C1187c) hashMapArr[8].get("AspectFrame");
            if (c1187c4 != null) {
                int[] iArr = (int[]) c1187c4.m2400g(this.f4070f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i10 = iArr[2];
                int i11 = iArr[0];
                if (i10 <= i11 || (i8 = iArr[3]) <= (i9 = iArr[1])) {
                    return;
                }
                int i12 = (i10 - i11) + 1;
                int i13 = (i8 - i9) + 1;
                if (i12 < i13) {
                    int i14 = i12 + i13;
                    i13 = i14 - i13;
                    i12 = i14 - i13;
                }
                C1187c m2396c = C1187c.m2396c(i12, this.f4070f);
                C1187c m2396c2 = C1187c.m2396c(i13, this.f4070f);
                hashMapArr[0].put("ImageWidth", m2396c);
                hashMapArr[0].put("ImageLength", m2396c2);
            }
        }
    }

    /* renamed from: h */
    public final void m2411h(C1186b c1186b) {
        if (f4050l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c1186b);
        }
        c1186b.f4023o = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f4059u;
        c1186b.m2393b(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = c1186b.readInt();
                byte[] bArr2 = new byte[4];
                c1186b.readFully(bArr2);
                int i8 = length + 8;
                if (i8 == 16 && !Arrays.equals(bArr2, f4061w)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f4062x)) {
                    return;
                }
                if (Arrays.equals(bArr2, f4060v)) {
                    byte[] bArr3 = new byte[readInt];
                    c1186b.readFully(bArr3);
                    int readInt2 = c1186b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f4072h = i8;
                        m2420r(0, bArr3);
                        m2426x();
                        m2423u(new C1186b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i9 = readInt + 4;
                c1186b.m2393b(i9);
                length = i8 + i9;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: i */
    public final void m2412i(C1186b c1186b) {
        boolean z8 = f4050l;
        if (z8) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c1186b);
        }
        c1186b.m2393b(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c1186b.readFully(bArr);
        c1186b.readFully(bArr2);
        c1186b.readFully(bArr3);
        int i8 = ByteBuffer.wrap(bArr).getInt();
        int i9 = ByteBuffer.wrap(bArr2).getInt();
        int i10 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i9];
        c1186b.m2393b(i8 - c1186b.f4022n);
        c1186b.readFully(bArr4);
        m2408e(new C1186b(bArr4), i8, 5);
        c1186b.m2393b(i10 - c1186b.f4022n);
        c1186b.f4023o = ByteOrder.BIG_ENDIAN;
        int readInt = c1186b.readInt();
        if (z8) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i11 = 0; i11 < readInt; i11++) {
            int readUnsignedShort = c1186b.readUnsignedShort();
            int readUnsignedShort2 = c1186b.readUnsignedShort();
            if (readUnsignedShort == f4040E.f4030a) {
                short readShort = c1186b.readShort();
                short readShort2 = c1186b.readShort();
                C1187c m2396c = C1187c.m2396c(readShort, this.f4070f);
                C1187c m2396c2 = C1187c.m2396c(readShort2, this.f4070f);
                HashMap[] hashMapArr = this.f4068d;
                hashMapArr[0].put("ImageLength", m2396c);
                hashMapArr[0].put("ImageWidth", m2396c2);
                if (z8) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            c1186b.m2393b(readUnsignedShort2);
        }
    }

    /* renamed from: j */
    public final void m2413j(C1190f c1190f) {
        m2418o(c1190f);
        m2421s(c1190f, 0);
        m2425w(c1190f, 0);
        m2425w(c1190f, 5);
        m2425w(c1190f, 4);
        m2426x();
        if (this.f4067c == 8) {
            HashMap[] hashMapArr = this.f4068d;
            C1187c c1187c = (C1187c) hashMapArr[1].get("MakerNote");
            if (c1187c != null) {
                C1190f c1190f2 = new C1190f(c1187c.f4029d);
                c1190f2.f4023o = this.f4070f;
                c1190f2.m2393b(6);
                m2421s(c1190f2, 9);
                C1187c c1187c2 = (C1187c) hashMapArr[9].get("ColorSpace");
                if (c1187c2 != null) {
                    hashMapArr[1].put("ColorSpace", c1187c2);
                }
            }
        }
    }

    /* renamed from: k */
    public final void m2414k(C1190f c1190f) {
        if (f4050l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c1190f);
        }
        m2413j(c1190f);
        HashMap[] hashMapArr = this.f4068d;
        C1187c c1187c = (C1187c) hashMapArr[0].get("JpgFromRaw");
        if (c1187c != null) {
            m2408e(new C1186b(c1187c.f4029d), (int) c1187c.f4028c, 5);
        }
        C1187c c1187c2 = (C1187c) hashMapArr[0].get("ISO");
        C1187c c1187c3 = (C1187c) hashMapArr[1].get("PhotographicSensitivity");
        if (c1187c2 == null || c1187c3 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", c1187c2);
    }

    /* renamed from: l */
    public final void m2415l(C1186b c1186b) {
        if (f4050l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c1186b);
        }
        c1186b.f4023o = ByteOrder.LITTLE_ENDIAN;
        c1186b.m2393b(f4063y.length);
        int readInt = c1186b.readInt() + 8;
        byte[] bArr = f4064z;
        c1186b.m2393b(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c1186b.readFully(bArr2);
                int readInt2 = c1186b.readInt();
                int i8 = length + 8;
                if (Arrays.equals(f4036A, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    c1186b.readFully(bArr3);
                    this.f4072h = i8;
                    m2420r(0, bArr3);
                    m2423u(new C1186b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i8 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c1186b.m2393b(readInt2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: m */
    public final void m2416m(C1186b c1186b, HashMap hashMap) {
        C1187c c1187c = (C1187c) hashMap.get("JPEGInterchangeFormat");
        C1187c c1187c2 = (C1187c) hashMap.get("JPEGInterchangeFormatLength");
        if (c1187c == null || c1187c2 == null) {
            return;
        }
        int m2398e = c1187c.m2398e(this.f4070f);
        int m2398e2 = c1187c2.m2398e(this.f4070f);
        if (this.f4067c == 7) {
            m2398e += this.f4073i;
        }
        if (m2398e > 0 && m2398e2 > 0 && this.f4066b == null && this.f4065a == null) {
            c1186b.m2393b(m2398e);
            c1186b.readFully(new byte[m2398e2]);
        }
        if (f4050l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + m2398e + ", length: " + m2398e2);
        }
    }

    /* renamed from: n */
    public final boolean m2417n(HashMap hashMap) {
        C1187c c1187c = (C1187c) hashMap.get("ImageLength");
        C1187c c1187c2 = (C1187c) hashMap.get("ImageWidth");
        if (c1187c == null || c1187c2 == null) {
            return false;
        }
        return c1187c.m2398e(this.f4070f) <= 512 && c1187c2.m2398e(this.f4070f) <= 512;
    }

    /* renamed from: o */
    public final void m2418o(C1190f c1190f) {
        ByteOrder m2403q = m2403q(c1190f);
        this.f4070f = m2403q;
        c1190f.f4023o = m2403q;
        int readUnsignedShort = c1190f.readUnsignedShort();
        int i8 = this.f4067c;
        if (i8 != 7 && i8 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c1190f.readInt();
        if (readInt < 8) {
            throw new IOException(AbstractC10303E.m16467u(readInt, "Invalid first Ifd offset: "));
        }
        int i9 = readInt - 8;
        if (i9 > 0) {
            c1190f.m2393b(i9);
        }
    }

    /* renamed from: p */
    public final void m2419p() {
        int i8 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f4068d;
            if (i8 >= hashMapArr.length) {
                return;
            }
            StringBuilder m16470x = AbstractC10303E.m16470x("The size of tag group[", i8, "]: ");
            m16470x.append(hashMapArr[i8].size());
            Log.d("ExifInterface", m16470x.toString());
            for (Map.Entry entry : hashMapArr[i8].entrySet()) {
                C1187c c1187c = (C1187c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + c1187c.toString() + ", tagValue: '" + c1187c.m2399f(this.f4070f) + "'");
            }
            i8++;
        }
    }

    /* renamed from: r */
    public final void m2420r(int i8, byte[] bArr) {
        C1190f c1190f = new C1190f(bArr);
        m2418o(c1190f);
        m2421s(c1190f, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0269  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2421s(C1190f c1190f, int i8) {
        HashMap[] hashMapArr;
        short s7;
        int i9;
        long j8;
        long j9;
        boolean z8;
        int i10;
        long j10;
        boolean z9;
        short s8;
        HashMap[] hashMapArr2;
        int readUnsignedShort;
        long j11;
        int i11 = i8;
        Integer valueOf = Integer.valueOf(c1190f.f4022n);
        HashSet hashSet = this.f4069e;
        hashSet.add(valueOf);
        short readShort = c1190f.readShort();
        boolean z10 = f4050l;
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) readShort));
        }
        if (readShort <= 0) {
            return;
        }
        short s9 = 0;
        while (true) {
            hashMapArr = this.f4068d;
            if (s9 >= readShort) {
                break;
            }
            int readUnsignedShort2 = c1190f.readUnsignedShort();
            int readUnsignedShort3 = c1190f.readUnsignedShort();
            int readInt = c1190f.readInt();
            long j12 = c1190f.f4022n + 4;
            C1188d c1188d = (C1188d) f4043H[i11].get(Integer.valueOf(readUnsignedShort2));
            if (z10) {
                s7 = readShort;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i11), Integer.valueOf(readUnsignedShort2), c1188d != null ? c1188d.f4031b : null, Integer.valueOf(readUnsignedShort3), Integer.valueOf(readInt)));
            } else {
                s7 = readShort;
            }
            if (c1188d == null) {
                if (z10) {
                    Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + readUnsignedShort2);
                }
                i9 = readUnsignedShort2;
            } else {
                if (readUnsignedShort3 > 0) {
                    if (readUnsignedShort3 < f4038C.length) {
                        int i12 = c1188d.f4032c;
                        if (i12 == 7 || readUnsignedShort3 == 7 || i12 == readUnsignedShort3 || (i10 = c1188d.f4033d) == readUnsignedShort3) {
                            i9 = readUnsignedShort2;
                        } else {
                            i9 = readUnsignedShort2;
                            if (((i12 != 4 && i10 != 4) || readUnsignedShort3 != 3) && (((i12 != 9 && i10 != 9) || readUnsignedShort3 != 8) && ((i12 != 12 && i10 != 12) || readUnsignedShort3 != 11))) {
                                if (z10) {
                                    Log.d("ExifInterface", "Skip the tag entry since data format (" + f4037B[readUnsignedShort3] + ") is unexpected for tag: " + c1188d.f4031b);
                                }
                            }
                        }
                        if (readUnsignedShort3 == 7) {
                            readUnsignedShort3 = i12;
                        }
                        j8 = r6[readUnsignedShort3] * readInt;
                        if (j8 < 0 || j8 > 2147483647L) {
                            if (z10) {
                                j9 = j8;
                                Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + readInt);
                            } else {
                                j9 = j8;
                            }
                            j8 = j9;
                            z8 = false;
                            if (z8) {
                                if (j8 > 4) {
                                    z9 = z10;
                                    int readInt2 = c1190f.readInt();
                                    s8 = s9;
                                    if (z9) {
                                        hashMapArr2 = hashMapArr;
                                        Log.d("ExifInterface", "seek to data offset: " + readInt2);
                                    } else {
                                        hashMapArr2 = hashMapArr;
                                    }
                                    if (this.f4067c == 7) {
                                        if ("MakerNote".equals(c1188d.f4031b)) {
                                            this.f4073i = readInt2;
                                        } else if (i11 == 6 && "ThumbnailImage".equals(c1188d.f4031b)) {
                                            this.f4074j = readInt2;
                                            this.f4075k = readInt;
                                            C1187c m2396c = C1187c.m2396c(6, this.f4070f);
                                            j10 = j12;
                                            C1187c m2394a = C1187c.m2394a(this.f4074j, this.f4070f);
                                            C1187c m2394a2 = C1187c.m2394a(this.f4075k, this.f4070f);
                                            hashMapArr2[4].put("Compression", m2396c);
                                            hashMapArr2[4].put("JPEGInterchangeFormat", m2394a);
                                            hashMapArr2[4].put("JPEGInterchangeFormatLength", m2394a2);
                                            c1190f.m2402c(readInt2);
                                        }
                                    }
                                    j10 = j12;
                                    c1190f.m2402c(readInt2);
                                } else {
                                    j10 = j12;
                                    z9 = z10;
                                    s8 = s9;
                                    hashMapArr2 = hashMapArr;
                                }
                                Integer num = (Integer) f4046K.get(Integer.valueOf(i9));
                                if (z9) {
                                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j8);
                                }
                                if (num != null) {
                                    if (readUnsignedShort3 != 3) {
                                        if (readUnsignedShort3 == 4) {
                                            j11 = c1190f.readInt() & 4294967295L;
                                        } else if (readUnsignedShort3 == 8) {
                                            readUnsignedShort = c1190f.readShort();
                                        } else if (readUnsignedShort3 == 9 || readUnsignedShort3 == 13) {
                                            readUnsignedShort = c1190f.readInt();
                                        } else {
                                            j11 = -1;
                                        }
                                        if (!z9) {
                                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j11), c1188d.f4031b));
                                        }
                                        int i13 = c1190f.f4025q;
                                        if (j11 > 0 || (i13 != -1 && j11 >= i13)) {
                                            if (z9) {
                                                String m16468v = AbstractC10303E.m16468v(j11, "Skip jump into the IFD since its offset is invalid: ");
                                                if (i13 != -1) {
                                                    m16468v = m16468v + " (total length: " + i13 + ")";
                                                }
                                                Log.d("ExifInterface", m16468v);
                                            }
                                        } else if (!hashSet.contains(Integer.valueOf((int) j11))) {
                                            c1190f.m2402c(j11);
                                            m2421s(c1190f, num.intValue());
                                        } else if (z9) {
                                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j11 + ")");
                                        }
                                        c1190f.m2402c(j10);
                                    } else {
                                        readUnsignedShort = c1190f.readUnsignedShort();
                                    }
                                    j11 = readUnsignedShort;
                                    if (!z9) {
                                    }
                                    int i132 = c1190f.f4025q;
                                    if (j11 > 0) {
                                    }
                                    if (z9) {
                                    }
                                    c1190f.m2402c(j10);
                                } else {
                                    long j13 = j10;
                                    int i14 = c1190f.f4022n + this.f4072h;
                                    byte[] bArr = new byte[(int) j8];
                                    c1190f.readFully(bArr);
                                    C1187c c1187c = new C1187c(i14, bArr, readUnsignedShort3, readInt);
                                    hashMapArr2[i8].put(c1188d.f4031b, c1187c);
                                    String str = c1188d.f4031b;
                                    if ("DNGVersion".equals(str)) {
                                        this.f4067c = 3;
                                    }
                                    if ((("Make".equals(str) || "Model".equals(str)) && c1187c.m2399f(this.f4070f).contains("PENTAX")) || ("Compression".equals(str) && c1187c.m2398e(this.f4070f) == 65535)) {
                                        this.f4067c = 8;
                                    }
                                    if (c1190f.f4022n != j13) {
                                        c1190f.m2402c(j13);
                                    }
                                }
                            } else {
                                c1190f.m2402c(j12);
                                z9 = z10;
                                s8 = s9;
                            }
                            s9 = (short) (s8 + 1);
                            i11 = i8;
                            readShort = s7;
                            z10 = z9;
                        } else {
                            z8 = true;
                            if (z8) {
                            }
                            s9 = (short) (s8 + 1);
                            i11 = i8;
                            readShort = s7;
                            z10 = z9;
                        }
                    }
                }
                i9 = readUnsignedShort2;
                if (z10) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + readUnsignedShort3);
                }
            }
            j8 = 0;
            z8 = false;
            if (z8) {
            }
            s9 = (short) (s8 + 1);
            i11 = i8;
            readShort = s7;
            z10 = z9;
        }
        boolean z11 = z10;
        int readInt3 = c1190f.readInt();
        if (z11) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(readInt3)));
        }
        long j14 = readInt3;
        if (j14 <= 0) {
            if (z11) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + readInt3);
                return;
            }
            return;
        }
        if (hashSet.contains(Integer.valueOf(readInt3))) {
            if (z11) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + readInt3);
                return;
            }
            return;
        }
        c1190f.m2402c(j14);
        if (hashMapArr[4].isEmpty()) {
            m2421s(c1190f, 4);
        } else if (hashMapArr[5].isEmpty()) {
            m2421s(c1190f, 5);
        }
    }

    /* renamed from: t */
    public final void m2422t(String str, int i8, String str2) {
        HashMap[] hashMapArr = this.f4068d;
        if (hashMapArr[i8].isEmpty() || hashMapArr[i8].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i8];
        hashMap.put(str2, hashMap.get(str));
        hashMapArr[i8].remove(str);
    }

    /* renamed from: u */
    public final void m2423u(C1186b c1186b) {
        C1187c c1187c;
        int m2398e;
        HashMap hashMap = this.f4068d[4];
        C1187c c1187c2 = (C1187c) hashMap.get("Compression");
        if (c1187c2 == null) {
            m2416m(c1186b, hashMap);
            return;
        }
        int m2398e2 = c1187c2.m2398e(this.f4070f);
        if (m2398e2 != 1) {
            if (m2398e2 == 6) {
                m2416m(c1186b, hashMap);
                return;
            } else if (m2398e2 != 7) {
                return;
            }
        }
        C1187c c1187c3 = (C1187c) hashMap.get("BitsPerSample");
        if (c1187c3 != null) {
            int[] iArr = (int[]) c1187c3.m2400g(this.f4070f);
            int[] iArr2 = f4051m;
            if (Arrays.equals(iArr2, iArr) || (this.f4067c == 3 && (c1187c = (C1187c) hashMap.get("PhotometricInterpretation")) != null && (((m2398e = c1187c.m2398e(this.f4070f)) == 1 && Arrays.equals(iArr, f4052n)) || (m2398e == 6 && Arrays.equals(iArr, iArr2))))) {
                C1187c c1187c4 = (C1187c) hashMap.get("StripOffsets");
                C1187c c1187c5 = (C1187c) hashMap.get("StripByteCounts");
                if (c1187c4 == null || c1187c5 == null) {
                    return;
                }
                long[] m19537n = AbstractC12295c.m19537n(c1187c4.m2400g(this.f4070f));
                long[] m19537n2 = AbstractC12295c.m19537n(c1187c5.m2400g(this.f4070f));
                if (m19537n == null || m19537n.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (m19537n2 == null || m19537n2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (m19537n.length != m19537n2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j8 = 0;
                for (long j9 : m19537n2) {
                    j8 += j9;
                }
                byte[] bArr = new byte[(int) j8];
                this.f4071g = true;
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < m19537n.length; i10++) {
                    int i11 = (int) m19537n[i10];
                    int i12 = (int) m19537n2[i10];
                    if (i10 < m19537n.length - 1 && i11 + i12 != m19537n[i10 + 1]) {
                        this.f4071g = false;
                    }
                    int i13 = i11 - i8;
                    if (i13 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        c1186b.m2393b(i13);
                        int i14 = i8 + i13;
                        byte[] bArr2 = new byte[i12];
                        try {
                            c1186b.readFully(bArr2);
                            i8 = i14 + i12;
                            System.arraycopy(bArr2, 0, bArr, i9, i12);
                            i9 += i12;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i12 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i13 + " bytes.");
                        return;
                    }
                }
                if (this.f4071g) {
                    long j10 = m19537n[0];
                    return;
                }
                return;
            }
        }
        if (f4050l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* renamed from: v */
    public final void m2424v(int i8, int i9) {
        HashMap[] hashMapArr = this.f4068d;
        boolean isEmpty = hashMapArr[i8].isEmpty();
        boolean z8 = f4050l;
        if (isEmpty || hashMapArr[i9].isEmpty()) {
            if (z8) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        C1187c c1187c = (C1187c) hashMapArr[i8].get("ImageLength");
        C1187c c1187c2 = (C1187c) hashMapArr[i8].get("ImageWidth");
        C1187c c1187c3 = (C1187c) hashMapArr[i9].get("ImageLength");
        C1187c c1187c4 = (C1187c) hashMapArr[i9].get("ImageWidth");
        if (c1187c == null || c1187c2 == null) {
            if (z8) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (c1187c3 == null || c1187c4 == null) {
            if (z8) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int m2398e = c1187c.m2398e(this.f4070f);
        int m2398e2 = c1187c2.m2398e(this.f4070f);
        int m2398e3 = c1187c3.m2398e(this.f4070f);
        int m2398e4 = c1187c4.m2398e(this.f4070f);
        if (m2398e >= m2398e3 || m2398e2 >= m2398e4) {
            return;
        }
        HashMap hashMap = hashMapArr[i8];
        hashMapArr[i8] = hashMapArr[i9];
        hashMapArr[i9] = hashMap;
    }

    /* renamed from: w */
    public final void m2425w(C1190f c1190f, int i8) {
        C1187c m2396c;
        C1187c m2396c2;
        HashMap[] hashMapArr = this.f4068d;
        C1187c c1187c = (C1187c) hashMapArr[i8].get("DefaultCropSize");
        C1187c c1187c2 = (C1187c) hashMapArr[i8].get("SensorTopBorder");
        C1187c c1187c3 = (C1187c) hashMapArr[i8].get("SensorLeftBorder");
        C1187c c1187c4 = (C1187c) hashMapArr[i8].get("SensorBottomBorder");
        C1187c c1187c5 = (C1187c) hashMapArr[i8].get("SensorRightBorder");
        if (c1187c != null) {
            if (c1187c.f4026a == 5) {
                C1189e[] c1189eArr = (C1189e[]) c1187c.m2400g(this.f4070f);
                if (c1189eArr == null || c1189eArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c1189eArr));
                    return;
                }
                m2396c = C1187c.m2395b(c1189eArr[0], this.f4070f);
                m2396c2 = C1187c.m2395b(c1189eArr[1], this.f4070f);
            } else {
                int[] iArr = (int[]) c1187c.m2400g(this.f4070f);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                m2396c = C1187c.m2396c(iArr[0], this.f4070f);
                m2396c2 = C1187c.m2396c(iArr[1], this.f4070f);
            }
            hashMapArr[i8].put("ImageWidth", m2396c);
            hashMapArr[i8].put("ImageLength", m2396c2);
            return;
        }
        if (c1187c2 != null && c1187c3 != null && c1187c4 != null && c1187c5 != null) {
            int m2398e = c1187c2.m2398e(this.f4070f);
            int m2398e2 = c1187c4.m2398e(this.f4070f);
            int m2398e3 = c1187c5.m2398e(this.f4070f);
            int m2398e4 = c1187c3.m2398e(this.f4070f);
            if (m2398e2 <= m2398e || m2398e3 <= m2398e4) {
                return;
            }
            C1187c m2396c3 = C1187c.m2396c(m2398e2 - m2398e, this.f4070f);
            C1187c m2396c4 = C1187c.m2396c(m2398e3 - m2398e4, this.f4070f);
            hashMapArr[i8].put("ImageLength", m2396c3);
            hashMapArr[i8].put("ImageWidth", m2396c4);
            return;
        }
        C1187c c1187c6 = (C1187c) hashMapArr[i8].get("ImageLength");
        C1187c c1187c7 = (C1187c) hashMapArr[i8].get("ImageWidth");
        if (c1187c6 == null || c1187c7 == null) {
            C1187c c1187c8 = (C1187c) hashMapArr[i8].get("JPEGInterchangeFormat");
            C1187c c1187c9 = (C1187c) hashMapArr[i8].get("JPEGInterchangeFormatLength");
            if (c1187c8 == null || c1187c9 == null) {
                return;
            }
            int m2398e5 = c1187c8.m2398e(this.f4070f);
            int m2398e6 = c1187c8.m2398e(this.f4070f);
            c1190f.m2402c(m2398e5);
            byte[] bArr = new byte[m2398e6];
            c1190f.readFully(bArr);
            m2408e(new C1186b(bArr), m2398e5, i8);
        }
    }

    /* renamed from: x */
    public final void m2426x() {
        m2424v(0, 5);
        m2424v(0, 4);
        m2424v(5, 4);
        HashMap[] hashMapArr = this.f4068d;
        C1187c c1187c = (C1187c) hashMapArr[1].get("PixelXDimension");
        C1187c c1187c2 = (C1187c) hashMapArr[1].get("PixelYDimension");
        if (c1187c != null && c1187c2 != null) {
            hashMapArr[0].put("ImageWidth", c1187c);
            hashMapArr[0].put("ImageLength", c1187c2);
        }
        if (hashMapArr[4].isEmpty() && m2417n(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!m2417n(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m2422t("ThumbnailOrientation", 0, "Orientation");
        m2422t("ThumbnailImageLength", 0, "ImageLength");
        m2422t("ThumbnailImageWidth", 0, "ImageWidth");
        m2422t("ThumbnailOrientation", 5, "Orientation");
        m2422t("ThumbnailImageLength", 5, "ImageLength");
        m2422t("ThumbnailImageWidth", 5, "ImageWidth");
        m2422t("Orientation", 4, "ThumbnailOrientation");
        m2422t("ImageLength", 4, "ThumbnailImageLength");
        m2422t("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
