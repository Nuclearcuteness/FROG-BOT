package p125O4;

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
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: O4.j1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3400j1 implements InterfaceC11625z {
    public static final int $stable;
    public static final C3400j1 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3400j1 c3400j1 = new C3400j1();
        INSTANCE = c3400j1;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.playback.ExportedSubtitle", c3400j1, 4);
        c11574s.m18855m("uri", false);
        c11574s.m18855m("label", false);
        c11574s.m18855m("language", false);
        c11574s.m18855m("mimeType", true);
        descriptor = c11574s;
    }

    private C3400j1() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3410l1 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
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
                str2 = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                str3 = mo15789a.mo16089i(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                str4 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str4);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C3410l1(str, i8, str2, str3, str4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3410l1 c3410l1) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3410l1, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c3410l1.f12302a);
        mo15800a.mo16149E(serialDescriptor, 1, c3410l1.f12303b);
        mo15800a.mo16149E(serialDescriptor, 2, c3410l1.f12304c);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 3);
        String str = c3410l1.f12305d;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
