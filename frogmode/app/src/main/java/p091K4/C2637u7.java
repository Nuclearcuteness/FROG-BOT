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

/* renamed from: K4.u7 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2637u7 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2637u7 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2637u7 c2637u7 = new C2637u7();
        INSTANCE = c2637u7;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KonohaBangumi", c2637u7, 5);
        c11574s.m18855m("id", true);
        c11574s.m18855m("name", true);
        c11574s.m18855m("name_cn", true);
        c11574s.m18855m("search_names", true);
        c11574s.m18855m("confidence", true);
        descriptor = c11574s;
    }

    private C2637u7() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2665w7.f9534f;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{AbstractC10108l.m16126e0(C11561E.f49173a), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[3].getValue(), AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2665w7 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2665w7.f9534f;
        Integer num = null;
        String str = null;
        String str2 = null;
        List list = null;
        String str3 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 0, C11561E.f49173a, num);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str);
                i8 |= 2;
            } else if (mo18536n == 2) {
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                i8 |= 4;
            } else if (mo18536n == 3) {
                list = (List) mo15789a.mo16095u(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), list);
                i8 |= 8;
            } else {
                if (mo18536n != 4) {
                    throw new C10809e(mo18536n);
                }
                str3 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str3);
                i8 |= 16;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2665w7(i8, num, str, str2, list, str3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2665w7 c2665w7) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2665w7, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2651v7 c2651v7 = C2665w7.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        Integer num = c2665w7.f9535a;
        if (mo16156n || num != null) {
            mo15800a.mo16150F(serialDescriptor, 0, C11561E.f49173a, num);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c2665w7.f9536b;
        if (mo16156n2 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str2 = c2665w7.f9537c;
        if (mo16156n3 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str2);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        List list = c2665w7.f9538d;
        if (mo16156n4 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 3, (KSerializer) C2665w7.f9534f[3].getValue(), list);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        String str3 = c2665w7.f9539e;
        if (mo16156n5 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str3);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
