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
import p414v7.InterfaceC11625z;

/* renamed from: K4.Wb */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2309Wb implements InterfaceC11625z {
    public static final int $stable;
    public static final C2309Wb INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2309Wb c2309Wb = new C2309Wb();
        INSTANCE = c2309Wb;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.TmdbGroup", c2309Wb, 3);
        c11574s.m18855m("name", true);
        c11574s.m18855m("order", true);
        c11574s.m18855m("episodes", true);
        descriptor = c11574s;
    }

    private C2309Wb() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{AbstractC10108l.m16126e0(C11589d0.f49223a), C11561E.f49173a, C2335Yb.f8420d[2].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2335Yb deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2335Yb.f8420d;
        String str = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = (String) mo15789a.mo16093q(serialDescriptor, 0, C11589d0.f49223a, str);
                i8 |= 1;
            } else if (mo18536n == 1) {
                i9 = mo15789a.mo16096w(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                list = (List) mo15789a.mo16095u(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), list);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2335Yb(i8, str, i9, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2335Yb c2335Yb) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2335Yb, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2322Xb c2322Xb = C2335Yb.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2335Yb.f8421a;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 0, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        int i8 = c2335Yb.f8422b;
        if (mo16156n2 || i8 != 0) {
            mo15800a.mo16158r(1, i8, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        List list = c2335Yb.f8423c;
        if (mo16156n3 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 2, (KSerializer) C2335Yb.f8420d[2].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
