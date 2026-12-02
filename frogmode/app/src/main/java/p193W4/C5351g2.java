package p193W4;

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
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: W4.g2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5351g2 implements InterfaceC11625z {
    public static final int $stable;
    public static final C5351g2 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C5351g2 c5351g2 = new C5351g2();
        INSTANCE = c5351g2;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.ui.manga.MangaSource", c5351g2, 3);
        c11574s.m18855m("name", false);
        c11574s.m18855m("url", false);
        c11574s.m18855m("kind", false);
        descriptor = c11574s;
    }

    private C5351g2() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C5359i2 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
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
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                str3 = mo15789a.mo16089i(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C5359i2(i8, str, str2, str3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C5359i2 c5359i2) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c5359i2, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c5359i2.f21755a);
        mo15800a.mo16149E(serialDescriptor, 1, c5359i2.f21756b);
        mo15800a.mo16149E(serialDescriptor, 2, c5359i2.f21757c);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
