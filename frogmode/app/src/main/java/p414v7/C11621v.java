package p414v7;

import java.util.Arrays;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0916o;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p329l5.C9804Y0;
import p383r7.C10808d;
import p442z0.AbstractC12295c;

/* renamed from: v7.v */
/* loaded from: classes3.dex */
public final class C11621v implements KSerializer {

    /* renamed from: a */
    public final Enum[] f49279a;

    /* renamed from: b */
    public final C0916o f49280b;

    public C11621v(String str, Enum[] enumArr) {
        this.f49279a = enumArr;
        this.f49280b = AbstractC12295c.m19507B(new C9804Y0(this, 18, str));
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int mo15795l = decoder.mo15795l(getDescriptor());
        Enum[] enumArr = this.f49279a;
        if (mo15795l >= 0 && mo15795l < enumArr.length) {
            return enumArr[mo15795l];
        }
        throw new C10808d(mo15795l + " is not among valid " + getDescriptor().mo15775b() + " enum values, values size is " + enumArr.length);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f49280b.getValue();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Enum r52 = (Enum) obj;
        AbstractC5444k.m9028h(r52, "value");
        Enum[] enumArr = this.f49279a;
        int m2279m0 = AbstractC1145n.m2279m0(enumArr, r52);
        if (m2279m0 != -1) {
            encoder.mo15808m(getDescriptor(), m2279m0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r52);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().mo15775b());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(enumArr);
        AbstractC5444k.m9027g(arrays, "toString(...)");
        sb.append(arrays);
        throw new C10808d(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo15775b() + '>';
    }
}
