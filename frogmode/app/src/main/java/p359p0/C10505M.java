package p359p0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10336f;

/* renamed from: p0.M */
/* loaded from: classes.dex */
public final class C10505M extends AbstractC10517Z {

    /* renamed from: c */
    public final List f44617c;

    /* renamed from: d */
    public final ArrayList f44618d;

    /* renamed from: e */
    public final long f44619e;

    /* renamed from: f */
    public final long f44620f;

    public C10505M(List list, ArrayList arrayList, long j8, long j9) {
        this.f44617c = list;
        this.f44618d = arrayList;
        this.f44619e = j8;
        this.f44620f = j9;
    }

    @Override // p359p0.AbstractC10517Z
    /* renamed from: b */
    public final Shader mo16870b(long j8) {
        long j9 = this.f44619e;
        float m16555e = C10333c.m16533f(j9) == Float.POSITIVE_INFINITY ? C10336f.m16555e(j8) : C10333c.m16533f(j9);
        float m16552b = C10333c.m16534g(j9) == Float.POSITIVE_INFINITY ? C10336f.m16552b(j8) : C10333c.m16534g(j9);
        long j10 = this.f44620f;
        float m16555e2 = C10333c.m16533f(j10) == Float.POSITIVE_INFINITY ? C10336f.m16555e(j8) : C10333c.m16533f(j10);
        float m16552b2 = C10333c.m16534g(j10) == Float.POSITIVE_INFINITY ? C10336f.m16552b(j8) : C10333c.m16534g(j10);
        long m16042I = AbstractC10102f.m16042I(m16555e, m16552b);
        long m16042I2 = AbstractC10102f.m16042I(m16555e2, m16552b2);
        List list = this.f44617c;
        ArrayList arrayList = this.f44618d;
        AbstractC10513V.m16889J(list, arrayList);
        int m16906p = AbstractC10513V.m16906p(list);
        return new LinearGradient(C10333c.m16533f(m16042I), C10333c.m16534g(m16042I), C10333c.m16533f(m16042I2), C10333c.m16534g(m16042I2), AbstractC10513V.m16915y(m16906p, list), AbstractC10513V.m16916z(arrayList, list, m16906p), AbstractC10513V.m16883D(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10505M)) {
            return false;
        }
        C10505M c10505m = (C10505M) obj;
        return this.f44617c.equals(c10505m.f44617c) && AbstractC5444k.m9023c(this.f44618d, c10505m.f44618d) && C10333c.m16530c(this.f44619e, c10505m.f44619e) && C10333c.m16530c(this.f44620f, c10505m.f44620f);
    }

    public final int hashCode() {
        int hashCode = this.f44617c.hashCode() * 31;
        ArrayList arrayList = this.f44618d;
        return (AbstractC7166j.m12518l(this.f44620f) + ((AbstractC7166j.m12518l(this.f44619e) + ((hashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        String str;
        long j8 = this.f44619e;
        String str2 = "";
        if (AbstractC10102f.m16062j0(j8)) {
            str = "start=" + ((Object) C10333c.m16539l(j8)) + ", ";
        } else {
            str = "";
        }
        long j9 = this.f44620f;
        if (AbstractC10102f.m16062j0(j9)) {
            str2 = "end=" + ((Object) C10333c.m16539l(j9)) + ", ";
        }
        return "LinearGradient(colors=" + this.f44617c + ", stops=" + this.f44618d + ", " + str + str2 + "tileMode=" + ((Object) AbstractC10513V.m16888I(0)) + ')';
    }
}
