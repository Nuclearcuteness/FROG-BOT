package p005A4;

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
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: A4.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0173u implements InterfaceC11625z {
    public static final int $stable;
    public static final C0173u INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0173u c0173u = new C0173u();
        INSTANCE = c0173u;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.backup.SealedCredentials", c0173u, 6);
        c11574s.m18855m("kdf", true);
        c11574s.m18855m("iterations", true);
        c11574s.m18855m("salt", true);
        c11574s.m18855m("iv", true);
        c11574s.m18855m("ciphertext", true);
        c11574s.m18855m("services", true);
        descriptor = c11574s;
    }

    private C0173u() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C0175w.f621g;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, C11561E.f49173a, c11589d0, c11589d0, c11589d0, interfaceC0908gArr[5].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0175w deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C0175w.f621g;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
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
                    i9 = mo15789a.mo16096w(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str3 = mo15789a.mo16089i(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str4 = mo15789a.mo16089i(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 5, (KSerializer) interfaceC0908gArr[5].getValue(), list);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C0175w(i8, str, i9, str2, str3, str4, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0175w c0175w) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0175w, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C0174v c0174v = C0175w.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c0175w.f622a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "pbkdf2-hmac-sha256")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        int i8 = c0175w.f623b;
        if (mo16156n2 || i8 != 210000) {
            mo15800a.mo16158r(1, i8, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str2 = c0175w.f624c;
        if (mo16156n3 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 2, str2);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        String str3 = c0175w.f625d;
        if (mo16156n4 || !AbstractC5444k.m9023c(str3, "")) {
            mo15800a.mo16149E(serialDescriptor, 3, str3);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 4);
        String str4 = c0175w.f626e;
        if (mo16156n5 || !AbstractC5444k.m9023c(str4, "")) {
            mo15800a.mo16149E(serialDescriptor, 4, str4);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 5);
        List list = c0175w.f627f;
        if (mo16156n6 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 5, (KSerializer) C0175w.f621g[5].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
