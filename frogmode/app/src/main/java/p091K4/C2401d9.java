package p091K4;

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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: K4.d9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2401d9 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2401d9 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2401d9 c2401d9 = new C2401d9();
        INSTANCE = c2401d9;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.MalUser", c2401d9, 5);
        c11574s.m18855m("id", false);
        c11574s.m18855m("name", false);
        c11574s.m18855m("picture", true);
        c11574s.m18855m("joined_at", true);
        c11574s.m18855m("anime_statistics", true);
        descriptor = c11574s;
    }

    private C2401d9() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{C11561E.f49173a, c11589d0, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(C2680x8.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2429f9 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        C2708z8 c2708z8 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                i8 |= 4;
            } else if (mo18536n == 3) {
                str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                i8 |= 8;
            } else {
                if (mo18536n != 4) {
                    throw new C10809e(mo18536n);
                }
                c2708z8 = (C2708z8) mo15789a.mo16093q(serialDescriptor, 4, C2680x8.INSTANCE, c2708z8);
                i8 |= 16;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2429f9(i8, i9, str, str2, str3, c2708z8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2429f9 c2429f9) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2429f9, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c2429f9.f8792a, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 1, c2429f9.f8793b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        String str = c2429f9.f8794c;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        String str2 = c2429f9.f8795d;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 4);
        C2708z8 c2708z8 = c2429f9.f8796e;
        if (mo16156n3 || c2708z8 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C2680x8.INSTANCE, c2708z8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
