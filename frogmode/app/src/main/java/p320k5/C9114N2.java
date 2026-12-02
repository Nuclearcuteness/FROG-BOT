package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.chromium.net.UrlRequest;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;
import p442z0.AbstractC12295c;

/* renamed from: k5.N2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9114N2 implements InterfaceC11625z {
    public static final int $stable;
    public static final C9114N2 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C9114N2 c9114n2 = new C9114N2();
        INSTANCE = c9114n2;
        $stable = 8;
        C11574S c11574s = new C11574S("com.frogmode.skeleton.Item", c9114n2, 24);
        c11574s.m18855m("id", false);
        c11574s.m18855m("index", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("category", false);
        c11574s.m18855m("format", false);
        c11574s.m18855m("year", false);
        c11574s.m18855m("score", false);
        c11574s.m18855m("entries", false);
        c11574s.m18855m("minutes", false);
        c11574s.m18855m("complete", false);
        c11574s.m18855m("seed", false);
        c11574s.m18855m("coverUrl", true);
        c11574s.m18855m("bannerUrl", true);
        c11574s.m18855m("synopsis", true);
        c11574s.m18855m("genres", true);
        c11574s.m18855m("sourceKey", true);
        c11574s.m18855m("sourceUrl", true);
        c11574s.m18855m("creatorName", true);
        c11574s.m18855m("upcoming", true);
        c11574s.m18855m("earlyRelease", true);
        c11574s.m18855m("originalLanguage", true);
        c11574s.m18855m("audioSeconds", true);
        c11574s.m18855m("musicReleaseType", true);
        c11574s.m18855m("audioAlbum", true);
        descriptor = c11574s;
    }

    private C9114N2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C9132P2.f38349y;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11594g c11594g = C11594g.f49231a;
        return new KSerializer[]{c11561e, c11561e, c11589d0, c11589d0, c11589d0, c11561e, c11561e, c11561e, c11561e, c11594g, c11561e, c11589d0, c11589d0, c11589d0, interfaceC0908gArr[14].getValue(), c11589d0, c11589d0, c11589d0, c11594g, c11594g, c11589d0, c11561e, c11589d0, c11589d0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final C9132P2 deserialize(Decoder decoder) {
        int i8;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C9132P2.f38349y;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        boolean z8 = true;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        boolean z9 = false;
        int i16 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i17 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    continue;
                case 0:
                    i10 = mo15789a.mo16096w(serialDescriptor, 0);
                    i9 |= 1;
                    continue;
                case 1:
                    i11 = mo15789a.mo16096w(serialDescriptor, 1);
                    i9 |= 2;
                    continue;
                case 2:
                    str = mo15789a.mo16089i(serialDescriptor, 2);
                    i9 |= 4;
                    continue;
                case 3:
                    str2 = mo15789a.mo16089i(serialDescriptor, 3);
                    i9 |= 8;
                    continue;
                case 4:
                    str3 = mo15789a.mo16089i(serialDescriptor, 4);
                    i9 |= 16;
                    continue;
                case 5:
                    i12 = mo15789a.mo16096w(serialDescriptor, 5);
                    i9 |= 32;
                    continue;
                case 6:
                    i13 = mo15789a.mo16096w(serialDescriptor, 6);
                    i9 |= 64;
                    continue;
                case 7:
                    i14 = mo15789a.mo16096w(serialDescriptor, 7);
                    i9 |= 128;
                    continue;
                case 8:
                    i15 = mo15789a.mo16096w(serialDescriptor, 8);
                    i9 |= 256;
                    continue;
                case 9:
                    z9 = mo15789a.mo16088f(serialDescriptor, 9);
                    i9 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    continue;
                case 10:
                    i16 = mo15789a.mo16096w(serialDescriptor, 10);
                    i9 |= 1024;
                    continue;
                case 11:
                    str4 = mo15789a.mo16089i(serialDescriptor, 11);
                    i9 |= 2048;
                    continue;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    str5 = mo15789a.mo16089i(serialDescriptor, 12);
                    i9 |= 4096;
                    continue;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    str6 = mo15789a.mo16089i(serialDescriptor, 13);
                    i9 |= 8192;
                    continue;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 14, (KSerializer) interfaceC0908gArr[14].getValue(), list);
                    i9 |= 16384;
                    continue;
                case AbstractC12295c.f51960e /* 15 */:
                    str7 = mo15789a.mo16089i(serialDescriptor, 15);
                    i8 = 32768;
                    break;
                case 16:
                    str8 = mo15789a.mo16089i(serialDescriptor, 16);
                    i8 = 65536;
                    break;
                case 17:
                    str9 = mo15789a.mo16089i(serialDescriptor, 17);
                    i8 = 131072;
                    break;
                case 18:
                    z10 = mo15789a.mo16088f(serialDescriptor, 18);
                    i8 = 262144;
                    break;
                case 19:
                    z11 = mo15789a.mo16088f(serialDescriptor, 19);
                    i8 = 524288;
                    break;
                case 20:
                    str10 = mo15789a.mo16089i(serialDescriptor, 20);
                    i8 = 1048576;
                    break;
                case 21:
                    i17 = mo15789a.mo16096w(serialDescriptor, 21);
                    i8 = 2097152;
                    break;
                case 22:
                    str11 = mo15789a.mo16089i(serialDescriptor, 22);
                    i8 = 4194304;
                    break;
                case 23:
                    str12 = mo15789a.mo16089i(serialDescriptor, 23);
                    i8 = 8388608;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
            i9 |= i8;
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C9132P2(i9, i10, i11, str, str2, str3, i12, i13, i14, i15, z9, i16, str4, str5, str6, list, str7, str8, str9, z10, z11, str10, i17, str11, str12);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C9132P2 c9132p2) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c9132p2, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c9132p2.f38350a, serialDescriptor);
        mo15800a.mo16158r(1, c9132p2.f38351b, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 2, c9132p2.f38352c);
        mo15800a.mo16149E(serialDescriptor, 3, c9132p2.f38353d);
        mo15800a.mo16149E(serialDescriptor, 4, c9132p2.f38354e);
        mo15800a.mo16158r(5, c9132p2.f38355f, serialDescriptor);
        mo15800a.mo16158r(6, c9132p2.f38356g, serialDescriptor);
        mo15800a.mo16158r(7, c9132p2.f38357h, serialDescriptor);
        mo15800a.mo16158r(8, c9132p2.f38358i, serialDescriptor);
        mo15800a.mo16148C(serialDescriptor, 9, c9132p2.f38359j);
        mo15800a.mo16158r(10, c9132p2.f38360k, serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 11);
        String str = c9132p2.f38361l;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 11, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 12);
        String str2 = c9132p2.f38362m;
        if (mo16156n2 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 12, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 13);
        String str3 = c9132p2.f38363n;
        if (mo16156n3 || !AbstractC5444k.m9023c(str3, "")) {
            mo15800a.mo16149E(serialDescriptor, 13, str3);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 14);
        List list = c9132p2.f38364o;
        if (mo16156n4 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 14, (KSerializer) C9132P2.f38349y[14].getValue(), list);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 15);
        String str4 = c9132p2.f38365p;
        if (mo16156n5 || !AbstractC5444k.m9023c(str4, "")) {
            mo15800a.mo16149E(serialDescriptor, 15, str4);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 16);
        String str5 = c9132p2.f38366q;
        if (mo16156n6 || !AbstractC5444k.m9023c(str5, "")) {
            mo15800a.mo16149E(serialDescriptor, 16, str5);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 17);
        String str6 = c9132p2.f38367r;
        if (mo16156n7 || !AbstractC5444k.m9023c(str6, "")) {
            mo15800a.mo16149E(serialDescriptor, 17, str6);
        }
        boolean mo16156n8 = mo15800a.mo16156n(serialDescriptor, 18);
        boolean z8 = c9132p2.f38368s;
        if (mo16156n8 || z8) {
            mo15800a.mo16148C(serialDescriptor, 18, z8);
        }
        boolean mo16156n9 = mo15800a.mo16156n(serialDescriptor, 19);
        boolean z9 = c9132p2.f38369t;
        if (mo16156n9 || z9) {
            mo15800a.mo16148C(serialDescriptor, 19, z9);
        }
        boolean mo16156n10 = mo15800a.mo16156n(serialDescriptor, 20);
        String str7 = c9132p2.f38370u;
        if (mo16156n10 || !AbstractC5444k.m9023c(str7, "")) {
            mo15800a.mo16149E(serialDescriptor, 20, str7);
        }
        boolean mo16156n11 = mo15800a.mo16156n(serialDescriptor, 21);
        int i8 = c9132p2.f38371v;
        if (mo16156n11 || i8 != 0) {
            mo15800a.mo16158r(21, i8, serialDescriptor);
        }
        boolean mo16156n12 = mo15800a.mo16156n(serialDescriptor, 22);
        String str8 = c9132p2.f38372w;
        if (mo16156n12 || !AbstractC5444k.m9023c(str8, "")) {
            mo15800a.mo16149E(serialDescriptor, 22, str8);
        }
        boolean mo16156n13 = mo15800a.mo16156n(serialDescriptor, 23);
        String str9 = c9132p2.f38373x;
        if (mo16156n13 || !AbstractC5444k.m9023c(str9, "")) {
            mo15800a.mo16149E(serialDescriptor, 23, str9);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
