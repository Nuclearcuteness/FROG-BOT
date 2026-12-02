package p028D1;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p316k1.AbstractC8970b;

/* renamed from: D1.A */
/* loaded from: classes.dex */
public final class C0521A extends SpannableStringBuilder {

    /* renamed from: m */
    public final Class f1871m;

    /* renamed from: n */
    public final ArrayList f1872n;

    public C0521A(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f1872n = new ArrayList();
        AbstractC8970b.m15024i(cls, "watcherClass cannot be null");
        this.f1871m = cls;
    }

    /* renamed from: a */
    public final void m1273a() {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f1872n;
            if (i8 >= arrayList.size()) {
                return;
            }
            ((C0554z) arrayList.get(i8)).m1368a();
            i8++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: b */
    public final void m1274b() {
        m1277e();
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f1872n;
            if (i8 >= arrayList.size()) {
                return;
            }
            ((C0554z) arrayList.get(i8)).onTextChanged(this, 0, length(), length());
            i8++;
        }
    }

    /* renamed from: c */
    public final C0554z m1275c(Object obj) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f1872n;
            if (i8 >= arrayList.size()) {
                return null;
            }
            C0554z c0554z = (C0554z) arrayList.get(i8);
            if (c0554z.f1941m == obj) {
                return c0554z;
            }
            i8++;
        }
    }

    /* renamed from: d */
    public final boolean m1276d(Object obj) {
        if (obj != null) {
            return this.f1871m == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i8, int i9) {
        super.delete(i8, i9);
        return this;
    }

    /* renamed from: e */
    public final void m1277e() {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f1872n;
            if (i8 >= arrayList.size()) {
                return;
            }
            ((C0554z) arrayList.get(i8)).m1369b();
            i8++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        C0554z m1275c;
        if (m1276d(obj) && (m1275c = m1275c(obj)) != null) {
            obj = m1275c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        C0554z m1275c;
        if (m1276d(obj) && (m1275c = m1275c(obj)) != null) {
            obj = m1275c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        C0554z m1275c;
        if (m1276d(obj) && (m1275c = m1275c(obj)) != null) {
            obj = m1275c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i8, int i9, Class cls) {
        if (this.f1871m != cls) {
            return super.getSpans(i8, i9, cls);
        }
        C0554z[] c0554zArr = (C0554z[]) super.getSpans(i8, i9, C0554z.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, c0554zArr.length);
        for (int i10 = 0; i10 < c0554zArr.length; i10++) {
            objArr[i10] = c0554zArr[i10].f1941m;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i8, CharSequence charSequence) {
        super.insert(i8, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i8, int i9, Class cls) {
        if (cls == null || this.f1871m == cls) {
            cls = C0554z.class;
        }
        return super.nextSpanTransition(i8, i9, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        C0554z c0554z;
        if (m1276d(obj)) {
            c0554z = m1275c(obj);
            if (c0554z != null) {
                obj = c0554z;
            }
        } else {
            c0554z = null;
        }
        super.removeSpan(obj);
        if (c0554z != null) {
            this.f1872n.remove(c0554z);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i8, int i9, CharSequence charSequence) {
        replace(i8, i9, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i8, int i9, int i10) {
        if (m1276d(obj)) {
            C0554z c0554z = new C0554z(obj);
            this.f1872n.add(c0554z);
            obj = c0554z;
        }
        super.setSpan(obj, i8, i9, i10);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i8, int i9) {
        return new C0521A(this.f1871m, this, i8, i9);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i8, int i9) {
        super.delete(i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i8, CharSequence charSequence) {
        super.insert(i8, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i8, int i9, CharSequence charSequence, int i10, int i11) {
        replace(i8, i9, charSequence, i10, i11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i8, CharSequence charSequence, int i9, int i10) {
        super.insert(i8, charSequence, i9, i10);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i8, int i9, CharSequence charSequence) {
        m1273a();
        super.replace(i8, i9, charSequence);
        m1277e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c6) {
        super.append(c6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i8, CharSequence charSequence, int i9, int i10) {
        super.insert(i8, charSequence, i9, i10);
        return this;
    }

    public C0521A(Class cls, C0521A c0521a, int i8, int i9) {
        super(c0521a, i8, i9);
        this.f1872n = new ArrayList();
        AbstractC8970b.m15024i(cls, "watcherClass cannot be null");
        this.f1871m = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c6) {
        super.append(c6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c6) {
        super.append(c6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i8, int i9, CharSequence charSequence, int i10, int i11) {
        m1273a();
        super.replace(i8, i9, charSequence, i10, i11);
        m1277e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i8, int i9) {
        super.append(charSequence, i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i8, int i9) {
        super.append(charSequence, i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i8, int i9) {
        super.append(charSequence, i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i8) {
        super.append(charSequence, obj, i8);
        return this;
    }
}
