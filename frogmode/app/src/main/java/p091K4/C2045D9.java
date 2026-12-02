package p091K4;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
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

/* renamed from: K4.D9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2045D9 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2045D9 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2045D9 c2045d9 = new C2045D9();
        INSTANCE = c2045d9;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.OnePaceEpisode", c2045d9, 9);
        c11574s.m18855m("slug", false);
        c11574s.m18855m("arc", false);
        c11574s.m18855m("part", false);
        c11574s.m18855m("title", true);
        c11574s.m18855m("description", true);
        c11574s.m18855m("duration", true);
        c11574s.m18855m("still", true);
        c11574s.m18855m("special", true);
        c11574s.m18855m("groups", true);
        descriptor = c11574s;
    }

    private C2045D9() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2073F9.f7529j;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, C11561E.f49173a, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), C11594g.f49231a, interfaceC0908gArr[8].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2073F9 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2073F9.f7529j;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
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
                    str = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    i9 = mo15789a.mo16096w(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                    i8 |= 8;
                    break;
                case 4:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str4);
                    i8 |= 16;
                    break;
                case 5:
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str5);
                    i8 |= 32;
                    break;
                case 6:
                    str6 = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str6);
                    i8 |= 64;
                    break;
                case 7:
                    z9 = mo15789a.mo16088f(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 8, (KSerializer) interfaceC0908gArr[8].getValue(), list);
                    i8 |= 256;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2073F9(i8, str, str2, i9, str3, str4, str5, str6, z9, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2073F9 c2073f9) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2073f9, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c2073f9.f7530a);
        mo15800a.mo16149E(serialDescriptor, 1, c2073f9.f7531b);
        mo15800a.mo16158r(2, c2073f9.f7532c, serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 3);
        String str = c2073f9.f7533d;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 4);
        String str2 = c2073f9.f7534e;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 5);
        String str3 = c2073f9.f7535f;
        if (mo16156n3 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str3);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 6);
        String str4 = c2073f9.f7536g;
        if (mo16156n4 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 6, C11589d0.f49223a, str4);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 7);
        boolean z8 = c2073f9.f7537h;
        if (mo16156n5 || z8) {
            mo15800a.mo16148C(serialDescriptor, 7, z8);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 8);
        List list = c2073f9.f7538i;
        if (mo16156n6 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 8, (KSerializer) C2073F9.f7529j[8].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
