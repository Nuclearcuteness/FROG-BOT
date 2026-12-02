package p414v7;

import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;

/* renamed from: v7.A */
/* loaded from: classes.dex */
public final class C11557A extends C11574S {

    /* renamed from: l */
    public final boolean f49168l;

    public C11557A(String str, C11558B c11558b) {
        super(str, c11558b, 1);
        this.f49168l = true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [E6.g, java.lang.Object] */
    @Override // p414v7.C11574S
    public final boolean equals(Object obj) {
        int i8;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11557A) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.f49196a.equals(serialDescriptor.mo15775b())) {
                C11557A c11557a = (C11557A) obj;
                if (c11557a.f49168l && Arrays.equals((SerialDescriptor[]) this.f49205j.getValue(), (SerialDescriptor[]) c11557a.f49205j.getValue())) {
                    int mo15778e = serialDescriptor.mo15778e();
                    int i9 = this.f49198c;
                    if (i9 == mo15778e) {
                        while (i8 < i9) {
                            i8 = (AbstractC5444k.m9023c(mo15783k(i8).mo15775b(), serialDescriptor.mo15783k(i8).mo15775b()) && AbstractC5444k.m9023c(mo15783k(i8).mo15776c(), serialDescriptor.mo15783k(i8).mo15776c())) ? i8 + 1 : 0;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p414v7.C11574S, kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public final boolean mo15780g() {
        return this.f49168l;
    }

    @Override // p414v7.C11574S
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
