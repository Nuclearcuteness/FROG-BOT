package p039E4;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: E4.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0823a implements InterfaceC11625z {
    public static final int $stable;
    public static final C0823a INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0823a c0823a = new C0823a();
        INSTANCE = c0823a;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.library.CustomList", c0823a, 3);
        c11574s.m18855m("name", false);
        c11574s.m18855m("entries", true);
        c11574s.m18855m("createdAt", true);
        descriptor = c11574s;
    }

    private C0823a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11589d0.f49223a, C0827c.f2970d[1].getValue(), C11567K.f49184a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0827c deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C0827c.f2970d;
        String str = null;
        List list = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                list = (List) mo15789a.mo16095u(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), list);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                j8 = mo15789a.mo16091o(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C0827c(i8, j8, str, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0827c c0827c) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0827c, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c0827c.f2971a);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 1);
        List list = c0827c.f2972b;
        if (mo16156n || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 1, (KSerializer) C0827c.f2970d[1].getValue(), list);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 2);
        long j8 = c0827c.f2973c;
        if (mo16156n2 || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 2, j8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
