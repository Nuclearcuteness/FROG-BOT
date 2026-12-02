package p125O4;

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

/* renamed from: O4.g1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3385g1 implements InterfaceC11625z {
    public static final int $stable;
    public static final C3385g1 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C3385g1 c3385g1 = new C3385g1();
        INSTANCE = c3385g1;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.playback.ExportedEpisode", c3385g1, 7);
        c11574s.m18855m("downloadId", false);
        c11574s.m18855m("uri", false);
        c11574s.m18855m("fileName", false);
        c11574s.m18855m("metadata", false);
        c11574s.m18855m("sizeBytes", true);
        c11574s.m18855m("exportedAtMs", true);
        c11574s.m18855m("subtitles", true);
        descriptor = c11574s;
    }

    private C3385g1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C3395i1.f12269h;
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, C3379f0.INSTANCE, c11567k, c11567k, interfaceC0908gArr[6].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C3395i1 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C3395i1.f12269h;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        C3389h0 c3389h0 = null;
        long j8 = 0;
        long j9 = 0;
        boolean z8 = true;
        int i8 = 0;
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
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    c3389h0 = (C3389h0) mo15789a.mo16095u(serialDescriptor, 3, C3379f0.INSTANCE, c3389h0);
                    i8 |= 8;
                    break;
                case 4:
                    j8 = mo15789a.mo16091o(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    j9 = mo15789a.mo16091o(serialDescriptor, 5);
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
        return new C3395i1(i8, str, str2, str3, c3389h0, j8, j9, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C3395i1 c3395i1) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c3395i1, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c3395i1.f12270a);
        mo15800a.mo16149E(serialDescriptor, 1, c3395i1.f12271b);
        mo15800a.mo16149E(serialDescriptor, 2, c3395i1.f12272c);
        mo15800a.mo16154i(serialDescriptor, 3, C3379f0.INSTANCE, c3395i1.f12273d);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 4);
        long j8 = c3395i1.f12274e;
        if (mo16156n || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 4, j8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 5);
        long j9 = c3395i1.f12275f;
        if (mo16156n2 || j9 != 0) {
            mo15800a.mo16147B(serialDescriptor, 5, j9);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 6);
        List list = c3395i1.f12276g;
        if (mo16156n3 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 6, (KSerializer) C3395i1.f12269h[6].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
