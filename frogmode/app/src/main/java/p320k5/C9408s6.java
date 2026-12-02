package p320k5;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p193W4.C5351g2;
import p193W4.C5359i2;
import p193W4.C5404u;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: k5.s6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9408s6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C9408s6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C9408s6 c9408s6 = new C9408s6();
        INSTANCE = c9408s6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.frogmode.skeleton.OfflineChapter", c9408s6, 2);
        c11574s.m18855m("source", false);
        c11574s.m18855m("chapter", false);
        descriptor = c11574s;
    }

    private C9408s6() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C5351g2.INSTANCE, C5404u.INSTANCE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final C9426u6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        C5359i2 c5359i2 = null;
        C5411w c5411w = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                c5359i2 = (C5359i2) mo15789a.mo16095u(serialDescriptor, 0, C5351g2.INSTANCE, c5359i2);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                c5411w = (C5411w) mo15789a.mo16095u(serialDescriptor, 1, C5404u.INSTANCE, c5411w);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C9426u6(i8, c5359i2, c5411w);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C9426u6 c9426u6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c9426u6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16154i(serialDescriptor, 0, C5351g2.INSTANCE, c9426u6.f39799a);
        mo15800a.mo16154i(serialDescriptor, 1, C5404u.INSTANCE, c9426u6.f39800b);
        mo15800a.mo16153b(serialDescriptor);
    }
}
