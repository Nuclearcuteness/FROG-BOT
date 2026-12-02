package p066H4;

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
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: H4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1451d implements InterfaceC11625z {
    public static final int $stable;
    public static final C1451d INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1451d c1451d = new C1451d();
        INSTANCE = c1451d;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.profiles.LocalProfile", c1451d, 7);
        c11574s.m18855m("id", false);
        c11574s.m18855m("name", false);
        c11574s.m18855m("avatarUrl", true);
        c11574s.m18855m("colorIndex", true);
        c11574s.m18855m("createdAt", true);
        c11574s.m18855m("accountStepDone", true);
        c11574s.m18855m("pinHash", true);
        descriptor = c11574s;
    }

    private C1451d() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0), C11561E.f49173a, C11567K.f49184a, C11594g.f49231a, AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1453f deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str2 = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str3 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str4);
                    i8 |= 4;
                    break;
                case 3:
                    i9 = mo15789a.mo16096w(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    j8 = mo15789a.mo16091o(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    z9 = mo15789a.mo16088f(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1453f(i8, str2, str3, str4, i9, j8, z9, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1453f c1453f) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1453f, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c1453f.f5078a);
        mo15800a.mo16149E(serialDescriptor, 1, c1453f.f5079b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        String str = c1453f.f5080c;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        int i8 = c1453f.f5081d;
        if (mo16156n2 || i8 != 0) {
            mo15800a.mo16158r(3, i8, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 4);
        long j8 = c1453f.f5082e;
        if (mo16156n3 || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 4, j8);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 5);
        boolean z8 = c1453f.f5083f;
        if (mo16156n4 || z8) {
            mo15800a.mo16148C(serialDescriptor, 5, z8);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 6);
        String str2 = c1453f.f5084g;
        if (mo16156n5 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 6, C11589d0.f49223a, str2);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
