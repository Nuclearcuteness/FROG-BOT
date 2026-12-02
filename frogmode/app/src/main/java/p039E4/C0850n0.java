package p039E4;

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
import p414v7.InterfaceC11625z;

/* renamed from: E4.n0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C0850n0 implements InterfaceC11625z {
    public static final int $stable;
    public static final C0850n0 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0850n0 c0850n0 = new C0850n0();
        INSTANCE = c0850n0;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.library.WatchlistEntry", c0850n0, 6);
        c11574s.m18855m("anilistId", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("cover", false);
        c11574s.m18855m("format", true);
        c11574s.m18855m("averageScore", true);
        c11574s.m18855m("addedAt", true);
        descriptor = c11574s;
    }

    private C0850n0() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11561e, c11589d0, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), C11567K.f49184a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0854p0 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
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
                    str = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                    i8 |= 4;
                    break;
                case 3:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                    i8 |= 8;
                    break;
                case 4:
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 4, C11561E.f49173a, num);
                    i8 |= 16;
                    break;
                case 5:
                    j8 = mo15789a.mo16091o(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C0854p0(i8, i9, str, str2, str3, num, j8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0854p0 c0854p0) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0854p0, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c0854p0.f3045a, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 1, c0854p0.f3046b);
        C11589d0 c11589d0 = C11589d0.f49223a;
        mo15800a.mo16150F(serialDescriptor, 2, c11589d0, c0854p0.f3047c);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 3);
        String str = c0854p0.f3048d;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 3, c11589d0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 4);
        Integer num = c0854p0.f3049e;
        if (mo16156n2 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11561E.f49173a, num);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 5);
        long j8 = c0854p0.f3050f;
        if (mo16156n3 || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 5, j8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
