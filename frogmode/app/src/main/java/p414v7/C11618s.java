package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p129P.AbstractC3488b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p275f7.AbstractC7326b;
import p275f7.C7325a;
import p275f7.EnumC7327c;
import p398t7.C11140d;

/* renamed from: v7.s */
/* loaded from: classes.dex */
public final class C11618s implements KSerializer {

    /* renamed from: a */
    public static final C11618s f49270a = new C11618s();

    /* renamed from: b */
    public static final C11578W f49271b = new C11578W("kotlin.time.Duration", C11140d.f47430n);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i8 = C7325a.f30091p;
        String mo15786C = decoder.mo15786C();
        AbstractC5444k.m9028h(mo15786C, "value");
        try {
            return new C7325a(AbstractC3488b.m6404l(mo15786C));
        } catch (IllegalArgumentException e3) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("Invalid ISO duration string format: '", mo15786C, "'."), e3);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49271b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j8;
        long j9;
        int m12664f;
        long j10 = ((C7325a) obj).f30092m;
        int i8 = C7325a.f30091p;
        StringBuilder sb = new StringBuilder();
        if (j10 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z8 = true;
        if (j10 < 0) {
            j8 = ((-(j10 >> 1)) << 1) + (((int) j10) & 1);
            int i9 = AbstractC7326b.f30093a;
        } else {
            j8 = j10;
        }
        long m12664f2 = C7325a.m12664f(j8, EnumC7327c.f30098r);
        if (C7325a.m12662d(j8)) {
            j9 = 0;
            m12664f = 0;
        } else {
            j9 = 0;
            m12664f = (int) (C7325a.m12664f(j8, EnumC7327c.f30097q) % 60);
        }
        int m12664f3 = C7325a.m12662d(j8) ? 0 : (int) (C7325a.m12664f(j8, EnumC7327c.f30096p) % 60);
        int m12661c = C7325a.m12661c(j8);
        if (C7325a.m12662d(j10)) {
            m12664f2 = 9999999999999L;
        }
        boolean z9 = m12664f2 != j9;
        boolean z10 = (m12664f3 == 0 && m12661c == 0) ? false : true;
        if (m12664f == 0 && (!z10 || !z9)) {
            z8 = false;
        }
        if (z9) {
            sb.append(m12664f2);
            sb.append('H');
        }
        if (z8) {
            sb.append(m12664f);
            sb.append('M');
        }
        if (z10 || (!z9 && !z8)) {
            C7325a.m12660b(sb, m12664f3, m12661c, 9, "S", true);
        }
        encoder.mo15799D(sb.toString());
    }
}
