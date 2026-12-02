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

/* renamed from: K4.vc */
/* loaded from: classes.dex */
public final /* synthetic */ class C2656vc implements InterfaceC11625z {
    public static final int $stable;
    public static final C2656vc INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2656vc c2656vc = new C2656vc();
        INSTANCE = c2656vc;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.TmdbSeries", c2656vc, 5);
        c11574s.m18855m("id", true);
        c11574s.m18855m("name", true);
        c11574s.m18855m("original_name", true);
        c11574s.m18855m("first_air_date", true);
        c11574s.m18855m("seasons", true);
        descriptor = c11574s;
    }

    private C2656vc() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2684xc.f9608f;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{C11561E.f49173a, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[4].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2684xc deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2684xc.f9608f;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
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
                str = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str);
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
                list = (List) mo15789a.mo16095u(serialDescriptor, 4, (KSerializer) interfaceC0908gArr[4].getValue(), list);
                i8 |= 16;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2684xc(i8, i9, str, str2, str3, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2684xc c2684xc) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2684xc, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2670wc c2670wc = C2684xc.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c2684xc.f9609a;
        if (mo16156n || i8 != 0) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c2684xc.f9610b;
        if (mo16156n2 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str2 = c2684xc.f9611c;
        if (mo16156n3 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str2);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        String str3 = c2684xc.f9612d;
        if (mo16156n4 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str3);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        List list = c2684xc.f9613e;
        if (mo16156n5 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 4, (KSerializer) C2684xc.f9608f[4].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
