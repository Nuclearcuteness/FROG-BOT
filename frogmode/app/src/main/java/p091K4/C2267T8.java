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

/* renamed from: K4.T8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2267T8 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2267T8 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2267T8 c2267t8 = new C2267T8();
        INSTANCE = c2267t8;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.MalListStatus", c2267t8, 7);
        c11574s.m18855m("status", true);
        c11574s.m18855m("score", true);
        c11574s.m18855m("num_episodes_watched", true);
        c11574s.m18855m("is_rewatching", true);
        c11574s.m18855m("num_times_rewatched", true);
        c11574s.m18855m("updated_at", true);
        c11574s.m18855m("tags", true);
        descriptor = c11574s;
    }

    private C2267T8() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2293V8.f8298h;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{AbstractC10108l.m16126e0(c11589d0), c11561e, c11561e, C11594g.f49231a, c11561e, AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[6].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2293V8 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2293V8.f8298h;
        String str = null;
        String str2 = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 0, C11589d0.f49223a, str);
                    i8 |= 1;
                    break;
                case 1:
                    i9 = mo15789a.mo16096w(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    i10 = mo15789a.mo16096w(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    z9 = mo15789a.mo16088f(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    i11 = mo15789a.mo16096w(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str2);
                    i8 |= 32;
                    break;
                case 6:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 6, (KSerializer) interfaceC0908gArr[6].getValue(), list);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2293V8(i8, i9, i10, i11, str, str2, list, z9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2293V8 c2293v8) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2293v8, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2280U8 c2280u8 = C2293V8.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2293v8.f8299a;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 0, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        int i8 = c2293v8.f8300b;
        if (mo16156n2 || i8 != 0) {
            mo15800a.mo16158r(1, i8, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        int i9 = c2293v8.f8301c;
        if (mo16156n3 || i9 != 0) {
            mo15800a.mo16158r(2, i9, serialDescriptor);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        boolean z8 = c2293v8.f8302d;
        if (mo16156n4 || z8) {
            mo15800a.mo16148C(serialDescriptor, 3, z8);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        int i10 = c2293v8.f8303e;
        if (mo16156n5 || i10 != 0) {
            mo15800a.mo16158r(4, i10, serialDescriptor);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 5);
        String str2 = c2293v8.f8304f;
        if (mo16156n6 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str2);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 6);
        List list = c2293v8.f8305g;
        if (mo16156n7 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 6, (KSerializer) C2293V8.f8298h[6].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
