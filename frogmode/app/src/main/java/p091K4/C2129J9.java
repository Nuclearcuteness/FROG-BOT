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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: K4.J9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2129J9 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2129J9 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2129J9 c2129j9 = new C2129J9();
        INSTANCE = c2129j9;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.OnePaceFileGroup", c2129j9, 5);
        c11574s.m18855m("sub", true);
        c11574s.m18855m("dub", true);
        c11574s.m18855m("closedCaptions", true);
        c11574s.m18855m("variant", true);
        c11574s.m18855m("files", true);
        descriptor = c11574s;
    }

    private C2129J9() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2157L9.f7833f;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), C11594g.f49231a, AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[4].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2157L9 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2157L9.f7833f;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = (String) mo15789a.mo16093q(serialDescriptor, 0, C11589d0.f49223a, str);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str2);
                i8 |= 2;
            } else if (mo18536n == 2) {
                z9 = mo15789a.mo16088f(serialDescriptor, 2);
                i8 |= 4;
            } else if (mo18536n == 3) {
                str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                i8 |= 8;
            } else {
                if (mo18536n != 4) {
                    throw new C10809e(mo18536n);
                }
                list = (List) mo15789a.mo16095u(serialDescriptor, 4, (KSerializer) interfaceC0908gArr[4].getValue(), list);
                i8 |= 16;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2157L9(i8, str, str2, z9, str3, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2157L9 c2157l9) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2157l9, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2143K9 c2143k9 = C2157L9.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2157l9.f7834a;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 0, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str2 = c2157l9.f7835b;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        boolean z8 = c2157l9.f7836c;
        if (mo16156n3 || z8) {
            mo15800a.mo16148C(serialDescriptor, 2, z8);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        String str3 = c2157l9.f7837d;
        if (mo16156n4 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str3);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        List list = c2157l9.f7838e;
        if (mo16156n5 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 4, (KSerializer) C2157L9.f7833f[4].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
