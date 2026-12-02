package p359p0;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p395t2.AbstractC10980c;

/* renamed from: p0.U */
/* loaded from: classes3.dex */
public final class C10512U extends AbstractC10517Z {

    /* renamed from: c */
    public final List f44626c;

    /* renamed from: d */
    public final ArrayList f44627d;

    /* renamed from: e */
    public final long f44628e;

    /* renamed from: f */
    public final float f44629f;

    public C10512U(List list, ArrayList arrayList, long j8, float f8) {
        this.f44626c = list;
        this.f44627d = arrayList;
        this.f44628e = j8;
        this.f44629f = f8;
    }

    @Override // p359p0.AbstractC10517Z
    /* renamed from: b */
    public final Shader mo16870b(long j8) {
        float m16555e;
        float m16552b;
        long j9 = this.f44628e;
        if (AbstractC10102f.m16065m0(j9)) {
            long m16054b0 = AbstractC10102f.m16054b0(j8);
            m16555e = C10333c.m16533f(m16054b0);
            m16552b = C10333c.m16534g(m16054b0);
        } else {
            m16555e = C10333c.m16533f(j9) == Float.POSITIVE_INFINITY ? C10336f.m16555e(j8) : C10333c.m16533f(j9);
            m16552b = C10333c.m16534g(j9) == Float.POSITIVE_INFINITY ? C10336f.m16552b(j8) : C10333c.m16534g(j9);
        }
        long m16042I = AbstractC10102f.m16042I(m16555e, m16552b);
        float f8 = this.f44629f;
        if (f8 == Float.POSITIVE_INFINITY) {
            f8 = C10336f.m16554d(j8) / 2;
        }
        float f9 = f8;
        List list = this.f44626c;
        ArrayList arrayList = this.f44627d;
        AbstractC10513V.m16889J(list, arrayList);
        int m16906p = AbstractC10513V.m16906p(list);
        return new RadialGradient(C10333c.m16533f(m16042I), C10333c.m16534g(m16042I), f9, AbstractC10513V.m16915y(m16906p, list), AbstractC10513V.m16916z(arrayList, list, m16906p), AbstractC10513V.m16883D(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10512U)) {
            return false;
        }
        C10512U c10512u = (C10512U) obj;
        return this.f44626c.equals(c10512u.f44626c) && AbstractC5444k.m9023c(this.f44627d, c10512u.f44627d) && C10333c.m16530c(this.f44628e, c10512u.f44628e) && this.f44629f == c10512u.f44629f;
    }

    public final int hashCode() {
        int hashCode = this.f44626c.hashCode() * 31;
        ArrayList arrayList = this.f44627d;
        return AbstractC10980c.m17928j(this.f44629f, (AbstractC7166j.m12518l(this.f44628e) + ((hashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        String str;
        long j8 = this.f44628e;
        String str2 = "";
        if (AbstractC10102f.m16064l0(j8)) {
            str = "center=" + ((Object) C10333c.m16539l(j8)) + ", ";
        } else {
            str = "";
        }
        float f8 = this.f44629f;
        if (!Float.isInfinite(f8) && !Float.isNaN(f8)) {
            str2 = AbstractC10303E.m16469w("radius=", f8, ", ");
        }
        return "RadialGradient(colors=" + this.f44626c + ", stops=" + this.f44627d + ", " + str + str2 + "tileMode=" + ((Object) AbstractC10513V.m16888I(0)) + ')';
    }
}
