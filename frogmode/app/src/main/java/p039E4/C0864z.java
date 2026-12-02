package p039E4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.chromium.net.UrlRequest;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p050F6.C1120B;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: E4.z */
/* loaded from: classes.dex */
public final /* synthetic */ class C0864z implements InterfaceC11625z {
    public static final int $stable;
    public static final C0864z INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0864z c0864z = new C0864z();
        INSTANCE = c0864z;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.library.HistoryEntry", c0864z, 13);
        c11574s.m18855m("anilistId", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("cover", false);
        c11574s.m18855m("episodeNumber", false);
        c11574s.m18855m("episodeTitle", true);
        c11574s.m18855m("provider", false);
        c11574s.m18855m("category", false);
        c11574s.m18855m("positionMs", true);
        c11574s.m18855m("durationMs", true);
        c11574s.m18855m("updatedAt", true);
        c11574s.m18855m("watchedEpisodes", true);
        c11574s.m18855m("fromRemote", true);
        c11574s.m18855m("resumePoints", true);
        descriptor = c11574s;
    }

    private C0864z() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C0799B.f2860n;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{C11561E.f49173a, c11589d0, AbstractC10108l.m16126e0(c11589d0), C11616r.f49266a, AbstractC10108l.m16126e0(c11589d0), c11589d0, c11589d0, c11567k, c11567k, c11567k, interfaceC0908gArr[10].getValue(), C11594g.f49231a, interfaceC0908gArr[12].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0799B deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C0799B.f2860n;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        double d8 = 0.0d;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        boolean z9 = false;
        Set set = null;
        Map map = null;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    i9 = mo15789a.mo16096w(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str3);
                    i8 |= 4;
                    break;
                case 3:
                    d8 = mo15789a.mo16094s(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str);
                    i8 |= 16;
                    break;
                case 5:
                    str4 = mo15789a.mo16089i(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    str5 = mo15789a.mo16089i(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    j8 = mo15789a.mo16091o(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    j9 = mo15789a.mo16091o(serialDescriptor, 8);
                    i8 |= 256;
                    break;
                case 9:
                    j10 = mo15789a.mo16091o(serialDescriptor, 9);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                case 10:
                    set = (Set) mo15789a.mo16095u(serialDescriptor, 10, (KSerializer) interfaceC0908gArr[10].getValue(), set);
                    i8 |= 1024;
                    break;
                case 11:
                    z9 = mo15789a.mo16088f(serialDescriptor, 11);
                    i8 |= 2048;
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 12, (KSerializer) interfaceC0908gArr[12].getValue(), map);
                    i8 |= 4096;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C0799B(i8, i9, str2, str3, d8, str, str4, str5, j8, j9, j10, set, z9, map);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0799B c0799b) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0799b, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c0799b.f2861a, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 1, c0799b.f2862b);
        C11589d0 c11589d0 = C11589d0.f49223a;
        mo15800a.mo16150F(serialDescriptor, 2, c11589d0, c0799b.f2863c);
        mo15800a.mo16160v(serialDescriptor, 3, c0799b.f2864d);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 4);
        String str = c0799b.f2865e;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 4, c11589d0, str);
        }
        mo15800a.mo16149E(serialDescriptor, 5, c0799b.f2866f);
        mo15800a.mo16149E(serialDescriptor, 6, c0799b.f2867g);
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 7);
        long j8 = c0799b.f2868h;
        if (mo16156n2 || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 7, j8);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 8);
        long j9 = c0799b.f2869i;
        if (mo16156n3 || j9 != 0) {
            mo15800a.mo16147B(serialDescriptor, 8, j9);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 9);
        long j10 = c0799b.f2870j;
        if (mo16156n4 || j10 != 0) {
            mo15800a.mo16147B(serialDescriptor, 9, j10);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 10);
        InterfaceC0908g[] interfaceC0908gArr = C0799B.f2860n;
        Set set = c0799b.f2871k;
        if (mo16156n5 || !AbstractC5444k.m9023c(set, C1120B.f3914m)) {
            mo15800a.mo16154i(serialDescriptor, 10, (KSerializer) interfaceC0908gArr[10].getValue(), set);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 11);
        boolean z8 = c0799b.f2872l;
        if (mo16156n6 || z8) {
            mo15800a.mo16148C(serialDescriptor, 11, z8);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 12);
        Map map = c0799b.f2873m;
        if (mo16156n7 || !AbstractC5444k.m9023c(map, C1119A.f3913m)) {
            mo15800a.mo16154i(serialDescriptor, 12, (KSerializer) interfaceC0908gArr[12].getValue(), map);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
