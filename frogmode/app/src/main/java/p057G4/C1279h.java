package p057G4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: G4.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1279h implements InterfaceC11625z {
    public static final int $stable;
    public static final C1279h INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1279h c1279h = new C1279h();
        INSTANCE = c1279h;
        $stable = 8;
        C11574S c11574s = new C11574S("confirm", c1279h, 1);
        c11574s.m18855m("ok", false);
        descriptor = c11574s;
    }

    private C1279h() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11594g.f49231a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1281j deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else {
                if (mo18536n != 0) {
                    throw new C10809e(mo18536n);
                }
                z9 = mo15789a.mo16088f(serialDescriptor, 0);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1281j(i8, z9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1281j c1281j) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1281j, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16148C(serialDescriptor, 0, c1281j.f4401a);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
