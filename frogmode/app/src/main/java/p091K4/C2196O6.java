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

/* renamed from: K4.O6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2196O6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2196O6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2196O6 c2196o6 = new C2196O6();
        INSTANCE = c2196o6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KartoonsParser.Show", c2196o6, 6);
        c11574s.m18855m("_id", true);
        c11574s.m18855m("title", true);
        c11574s.m18855m("startYear", true);
        c11574s.m18855m("seasons", true);
        c11574s.m18855m("category", true);
        c11574s.m18855m("type", true);
        descriptor = c11574s;
    }

    private C2196O6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2224Q6.f8080g;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, AbstractC10108l.m16126e0(C11561E.f49173a), interfaceC0908gArr[3].getValue(), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2224Q6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2224Q6.f8080g;
        String str = null;
        String str2 = null;
        Integer num = null;
        List list = null;
        String str3 = null;
        String str4 = null;
        boolean z8 = true;
        int i8 = 0;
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
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 2, C11561E.f49173a, num);
                    i8 |= 4;
                    break;
                case 3:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), list);
                    i8 |= 8;
                    break;
                case 4:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str3);
                    i8 |= 16;
                    break;
                case 5:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str4);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2224Q6(i8, str, str2, num, list, str3, str4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2224Q6 c2224q6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2224q6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2210P6 c2210p6 = C2224Q6.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2224q6.f8081a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str2 = c2224q6.f8082b;
        if (mo16156n2 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 1, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        Integer num = c2224q6.f8083c;
        if (mo16156n3 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11561E.f49173a, num);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        List list = c2224q6.f8084d;
        if (mo16156n4 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 3, (KSerializer) C2224Q6.f8080g[3].getValue(), list);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        String str3 = c2224q6.f8085e;
        if (mo16156n5 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str3);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 5);
        String str4 = c2224q6.f8086f;
        if (mo16156n6 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str4);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
