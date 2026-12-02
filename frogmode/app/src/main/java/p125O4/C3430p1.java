package p125O4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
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
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: O4.p1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3430p1 implements InterfaceC11625z {
    public static final int $stable;
    public static final C3430p1 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3430p1 c3430p1 = new C3430p1();
        INSTANCE = c3430p1;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.playback.ExternalPlaybackSession", c3430p1, 6);
        c11574s.m18855m("anilistId", false);
        c11574s.m18855m("episodeNumber", false);
        c11574s.m18855m("durationMsHint", true);
        c11574s.m18855m("totalEpisodes", true);
        c11574s.m18855m("nextEpisode", true);
        c11574s.m18855m("nextEpisodeTitle", true);
        descriptor = c11574s;
    }

    private C3430p1() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        C11616r c11616r = C11616r.f49266a;
        return new KSerializer[]{c11561e, c11616r, C11567K.f49184a, AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11616r), AbstractC10108l.m16126e0(C11589d0.f49223a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3440r1 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        double d8 = 0.0d;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        Double d9 = null;
        String str = null;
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
                    d8 = mo15789a.mo16094s(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    j8 = mo15789a.mo16091o(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 3, C11561E.f49173a, num);
                    i8 |= 8;
                    break;
                case 4:
                    d9 = (Double) mo15789a.mo16093q(serialDescriptor, 4, C11616r.f49266a, d9);
                    i8 |= 16;
                    break;
                case 5:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C3440r1(i8, i9, d8, j8, num, d9, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3440r1 c3440r1) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3440r1, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c3440r1.f12426a, serialDescriptor);
        mo15800a.mo16160v(serialDescriptor, 1, c3440r1.f12427b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        long j8 = c3440r1.f12428c;
        if (mo16156n || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 2, j8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        Integer num = c3440r1.f12429d;
        if (mo16156n2 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11561E.f49173a, num);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 4);
        Double d8 = c3440r1.f12430e;
        if (mo16156n3 || d8 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11616r.f49266a, d8);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 5);
        String str = c3440r1.f12431f;
        if (mo16156n4 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
