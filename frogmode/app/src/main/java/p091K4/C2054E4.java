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
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: K4.E4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2054E4 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2054E4 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2054E4 c2054e4 = new C2054E4();
        INSTANCE = c2054e4;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.CachedMapping", c2054e4, 1);
        c11574s.m18855m("anilistId", false);
        descriptor = c11574s;
    }

    private C2054E4() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{AbstractC10108l.m16126e0(C11561E.f49173a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2082G4 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else {
                if (mo18536n != 0) {
                    throw new C10809e(mo18536n);
                }
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 0, C11561E.f49173a, num);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2082G4(i8, num);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2082G4 c2082g4) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2082g4, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16150F(serialDescriptor, 0, C11561E.f49173a, c2082g4.f7570a);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
