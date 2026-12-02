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
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: K4.N8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2184N8 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2184N8 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2184N8 c2184n8 = new C2184N8();
        INSTANCE = c2184n8;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.MalListItem", c2184n8, 2);
        c11574s.m18855m("node", false);
        c11574s.m18855m("list_status", true);
        descriptor = c11574s;
    }

    private C2184N8() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C2638u8.INSTANCE, AbstractC10108l.m16126e0(C2267T8.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2212P8 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        C2666w8 c2666w8 = null;
        C2293V8 c2293v8 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                c2666w8 = (C2666w8) mo15789a.mo16095u(serialDescriptor, 0, C2638u8.INSTANCE, c2666w8);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                c2293v8 = (C2293V8) mo15789a.mo16093q(serialDescriptor, 1, C2267T8.INSTANCE, c2293v8);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2212P8(i8, c2666w8, c2293v8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2212P8 c2212p8) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2212p8, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16154i(serialDescriptor, 0, C2638u8.INSTANCE, c2212p8.f8046a);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 1);
        C2293V8 c2293v8 = c2212p8.f8047b;
        if (mo16156n || c2293v8 != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C2267T8.INSTANCE, c2293v8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
