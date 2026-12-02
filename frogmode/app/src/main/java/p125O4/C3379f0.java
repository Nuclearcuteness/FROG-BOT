package p125O4;

import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SkipTimes$$serializer;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.chromium.net.UrlRequest;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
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

/* renamed from: O4.f0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3379f0 implements InterfaceC11625z {
    public static final int $stable;
    public static final C3379f0 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3379f0 c3379f0 = new C3379f0();
        INSTANCE = c3379f0;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.playback.EpisodeDownloadMetadata", c3379f0, 21);
        c11574s.m18855m("anilistId", false);
        c11574s.m18855m("seriesTitle", false);
        c11574s.m18855m("episodeNumber", false);
        c11574s.m18855m("episodeTitle", true);
        c11574s.m18855m("filler", true);
        c11574s.m18855m("artworkUrl", true);
        c11574s.m18855m("provider", false);
        c11574s.m18855m("category", false);
        c11574s.m18855m("frogHead", true);
        c11574s.m18855m("variant", true);
        c11574s.m18855m("hardSubsOnly", true);
        c11574s.m18855m("referer", true);
        c11574s.m18855m("headers", true);
        c11574s.m18855m("playlistKey", true);
        c11574s.m18855m("subtitles", true);
        c11574s.m18855m("quality", true);
        c11574s.m18855m("streamType", true);
        c11574s.m18855m("requestedQuality", true);
        c11574s.m18855m("attemptedProviders", true);
        c11574s.m18855m("freshResolves", true);
        c11574s.m18855m("skip", true);
        descriptor = c11574s;
    }

    private C3379f0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C3389h0.f12231v;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11594g c11594g = C11594g.f49231a;
        return new KSerializer[]{c11561e, c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0), c11594g, AbstractC10108l.m16126e0(c11589d0), c11589d0, c11589d0, AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), c11594g, AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[12].getValue(), AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[14].getValue(), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[18].getValue(), c11561e, AbstractC10108l.m16126e0(SkipTimes$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3389h0 deserialize(Decoder decoder) {
        String str;
        int i8;
        String str2;
        String str3;
        String str4;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C3389h0.f12231v;
        Integer num = null;
        String str5 = null;
        String str6 = null;
        List list = null;
        String str7 = null;
        String str8 = null;
        Map map = null;
        String str9 = null;
        List list2 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        SkipTimes skipTimes = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        int i9 = 0;
        boolean z8 = true;
        int i10 = 0;
        boolean z9 = false;
        boolean z10 = false;
        int i11 = 0;
        while (z8) {
            String str17 = str10;
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    str10 = str17;
                    str12 = str12;
                    str5 = str5;
                    z8 = false;
                case 0:
                    str2 = str5;
                    str3 = str12;
                    i10 = mo15789a.mo16096w(serialDescriptor, 0);
                    i9 |= 1;
                    str10 = str17;
                    str12 = str3;
                    str5 = str2;
                case 1:
                    str2 = str5;
                    str4 = str17;
                    str13 = mo15789a.mo16089i(serialDescriptor, 1);
                    i9 |= 2;
                    str10 = str4;
                    str5 = str2;
                case 2:
                    str2 = str5;
                    str4 = str17;
                    str14 = mo15789a.mo16089i(serialDescriptor, 2);
                    i9 |= 4;
                    str10 = str4;
                    str5 = str2;
                case 3:
                    str2 = str5;
                    str3 = str12;
                    str10 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str17);
                    i9 |= 8;
                    str12 = str3;
                    str5 = str2;
                case 4:
                    str2 = str5;
                    z9 = mo15789a.mo16088f(serialDescriptor, 4);
                    i9 |= 16;
                    str10 = str17;
                    str5 = str2;
                case 5:
                    str2 = str5;
                    str12 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str12);
                    i9 |= 32;
                    str10 = str17;
                    str5 = str2;
                case 6:
                    str15 = mo15789a.mo16089i(serialDescriptor, 6);
                    i9 |= 64;
                    str10 = str17;
                case 7:
                    str16 = mo15789a.mo16089i(serialDescriptor, 7);
                    i9 |= 128;
                    str10 = str17;
                case 8:
                    str = str12;
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 8, C11561E.f49173a, num);
                    i9 |= 256;
                    str10 = str17;
                    str12 = str;
                case 9:
                    str = str12;
                    str7 = (String) mo15789a.mo16093q(serialDescriptor, 9, C11589d0.f49223a, str7);
                    i9 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    str10 = str17;
                    str12 = str;
                case 10:
                    z10 = mo15789a.mo16088f(serialDescriptor, 10);
                    i9 |= 1024;
                    str10 = str17;
                case 11:
                    str = str12;
                    str8 = (String) mo15789a.mo16093q(serialDescriptor, 11, C11589d0.f49223a, str8);
                    i9 |= 2048;
                    str10 = str17;
                    str12 = str;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    str = str12;
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 12, (KSerializer) interfaceC0908gArr[12].getValue(), map);
                    i9 |= 4096;
                    str10 = str17;
                    str12 = str;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    str = str12;
                    str11 = (String) mo15789a.mo16093q(serialDescriptor, 13, C11589d0.f49223a, str11);
                    i9 |= 8192;
                    str10 = str17;
                    str12 = str;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    str = str12;
                    list = (List) mo15789a.mo16095u(serialDescriptor, 14, (KSerializer) interfaceC0908gArr[14].getValue(), list);
                    i9 |= 16384;
                    str10 = str17;
                    str12 = str;
                case AbstractC12295c.f51960e /* 15 */:
                    str = str12;
                    str6 = (String) mo15789a.mo16093q(serialDescriptor, 15, C11589d0.f49223a, str6);
                    i8 = 32768;
                    i9 |= i8;
                    str10 = str17;
                    str12 = str;
                case 16:
                    str = str12;
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 16, C11589d0.f49223a, str5);
                    i8 = 65536;
                    i9 |= i8;
                    str10 = str17;
                    str12 = str;
                case 17:
                    str = str12;
                    str9 = (String) mo15789a.mo16093q(serialDescriptor, 17, C11589d0.f49223a, str9);
                    i8 = 131072;
                    i9 |= i8;
                    str10 = str17;
                    str12 = str;
                case 18:
                    str = str12;
                    list2 = (List) mo15789a.mo16095u(serialDescriptor, 18, (KSerializer) interfaceC0908gArr[18].getValue(), list2);
                    i8 = 262144;
                    i9 |= i8;
                    str10 = str17;
                    str12 = str;
                case 19:
                    i11 = mo15789a.mo16096w(serialDescriptor, 19);
                    i9 |= 524288;
                    str10 = str17;
                case 20:
                    str = str12;
                    skipTimes = (SkipTimes) mo15789a.mo16093q(serialDescriptor, 20, SkipTimes$$serializer.INSTANCE, skipTimes);
                    i8 = 1048576;
                    i9 |= i8;
                    str10 = str17;
                    str12 = str;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        String str18 = str5;
        mo15789a.mo16087b(serialDescriptor);
        List list3 = list2;
        SkipTimes skipTimes2 = skipTimes;
        return new C3389h0(i9, i10, str13, str14, str10, z9, str12, str15, str16, num, str7, z10, str8, map, str11, list, str6, str18, str9, list3, i11, skipTimes2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3389h0 c3389h0) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3389h0, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c3389h0.f12232a, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 1, c3389h0.f12233b);
        mo15800a.mo16149E(serialDescriptor, 2, c3389h0.f12234c);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 3);
        String str = c3389h0.f12235d;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 4);
        boolean z8 = c3389h0.f12236e;
        if (mo16156n2 || z8) {
            mo15800a.mo16148C(serialDescriptor, 4, z8);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 5);
        String str2 = c3389h0.f12237f;
        if (mo16156n3 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str2);
        }
        mo15800a.mo16149E(serialDescriptor, 6, c3389h0.f12238g);
        mo15800a.mo16149E(serialDescriptor, 7, c3389h0.f12239h);
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 8);
        Integer num = c3389h0.f12240i;
        if (mo16156n4 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 8, C11561E.f49173a, num);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 9);
        String str3 = c3389h0.f12241j;
        if (mo16156n5 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 9, C11589d0.f49223a, str3);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 10);
        boolean z9 = c3389h0.f12242k;
        if (mo16156n6 || z9) {
            mo15800a.mo16148C(serialDescriptor, 10, z9);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 11);
        String str4 = c3389h0.f12243l;
        if (mo16156n7 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 11, C11589d0.f49223a, str4);
        }
        boolean mo16156n8 = mo15800a.mo16156n(serialDescriptor, 12);
        InterfaceC0908g[] interfaceC0908gArr = C3389h0.f12231v;
        Map map = c3389h0.f12244m;
        if (mo16156n8 || !AbstractC5444k.m9023c(map, C1119A.f3913m)) {
            mo15800a.mo16154i(serialDescriptor, 12, (KSerializer) interfaceC0908gArr[12].getValue(), map);
        }
        boolean mo16156n9 = mo15800a.mo16156n(serialDescriptor, 13);
        String str5 = c3389h0.f12245n;
        if (mo16156n9 || str5 != null) {
            mo15800a.mo16150F(serialDescriptor, 13, C11589d0.f49223a, str5);
        }
        boolean mo16156n10 = mo15800a.mo16156n(serialDescriptor, 14);
        C1157z c1157z = C1157z.f3959m;
        List list = c3389h0.f12246o;
        if (mo16156n10 || !AbstractC5444k.m9023c(list, c1157z)) {
            mo15800a.mo16154i(serialDescriptor, 14, (KSerializer) interfaceC0908gArr[14].getValue(), list);
        }
        boolean mo16156n11 = mo15800a.mo16156n(serialDescriptor, 15);
        String str6 = c3389h0.f12247p;
        if (mo16156n11 || str6 != null) {
            mo15800a.mo16150F(serialDescriptor, 15, C11589d0.f49223a, str6);
        }
        boolean mo16156n12 = mo15800a.mo16156n(serialDescriptor, 16);
        String str7 = c3389h0.f12248q;
        if (mo16156n12 || str7 != null) {
            mo15800a.mo16150F(serialDescriptor, 16, C11589d0.f49223a, str7);
        }
        boolean mo16156n13 = mo15800a.mo16156n(serialDescriptor, 17);
        String str8 = c3389h0.f12249r;
        if (mo16156n13 || str8 != null) {
            mo15800a.mo16150F(serialDescriptor, 17, C11589d0.f49223a, str8);
        }
        boolean mo16156n14 = mo15800a.mo16156n(serialDescriptor, 18);
        List list2 = c3389h0.f12250s;
        if (mo16156n14 || !AbstractC5444k.m9023c(list2, c1157z)) {
            mo15800a.mo16154i(serialDescriptor, 18, (KSerializer) interfaceC0908gArr[18].getValue(), list2);
        }
        boolean mo16156n15 = mo15800a.mo16156n(serialDescriptor, 19);
        int i8 = c3389h0.f12251t;
        if (mo16156n15 || i8 != 0) {
            mo15800a.mo16158r(19, i8, serialDescriptor);
        }
        boolean mo16156n16 = mo15800a.mo16156n(serialDescriptor, 20);
        SkipTimes skipTimes = c3389h0.f12252u;
        if (mo16156n16 || skipTimes != null) {
            mo15800a.mo16150F(serialDescriptor, 20, SkipTimes$$serializer.INSTANCE, skipTimes);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
