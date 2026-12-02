package p280g3;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import p190W1.C5214b;

/* renamed from: g3.b */
/* loaded from: classes3.dex */
public final class C7477b {

    /* renamed from: a */
    public final ArrayList f30791a;

    /* renamed from: b */
    public final ArrayList f30792b;

    /* renamed from: c */
    public final StringBuilder f30793c;

    /* renamed from: d */
    public int f30794d;

    /* renamed from: e */
    public int f30795e;

    /* renamed from: f */
    public int f30796f;

    /* renamed from: g */
    public int f30797g;

    /* renamed from: h */
    public int f30798h;

    public C7477b(int i8, int i9) {
        ArrayList arrayList = new ArrayList();
        this.f30791a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f30792b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f30793c = sb;
        this.f30797g = i8;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.f30794d = 15;
        this.f30795e = 0;
        this.f30796f = 0;
        this.f30798h = i9;
    }

    /* renamed from: a */
    public final void m12986a(char c6) {
        StringBuilder sb = this.f30793c;
        if (sb.length() < 32) {
            sb.append(c6);
        }
    }

    /* renamed from: b */
    public final void m12987b() {
        StringBuilder sb = this.f30793c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f30791a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C7476a c7476a = (C7476a) arrayList.get(size);
                int i8 = c7476a.f30790c;
                if (i8 != length) {
                    return;
                }
                c7476a.f30790c = i8 - 1;
            }
        }
    }

    /* renamed from: c */
    public final C5214b m12988c(int i8) {
        float f8;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f30792b;
            if (i9 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i9));
            spannableStringBuilder.append('\n');
            i9++;
        }
        spannableStringBuilder.append((CharSequence) m12989d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i10 = this.f30795e + this.f30796f;
        int length = (32 - i10) - spannableStringBuilder.length();
        int i11 = i10 - length;
        int i12 = i8 != Integer.MIN_VALUE ? i8 : (this.f30797g != 2 || (Math.abs(i11) >= 3 && length >= 0)) ? (this.f30797g != 2 || i11 <= 0) ? 0 : 2 : 1;
        if (i12 != 1) {
            if (i12 == 2) {
                i10 = 32 - length;
            }
            f8 = ((i10 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f8 = 0.5f;
        }
        int i13 = this.f30794d;
        if (i13 > 7) {
            i13 -= 17;
        } else if (this.f30797g == 1) {
            i13 -= this.f30798h - 1;
        }
        return new C5214b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i13, 1, Integer.MIN_VALUE, f8, i12, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
    }

    /* renamed from: d */
    public final SpannableString m12989d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f30793c);
        int length = spannableStringBuilder.length();
        int i8 = 0;
        int i9 = -1;
        int i10 = -1;
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.f30791a;
            if (i8 >= arrayList.size()) {
                break;
            }
            C7476a c7476a = (C7476a) arrayList.get(i8);
            boolean z9 = c7476a.f30789b;
            int i14 = c7476a.f30788a;
            if (i14 != 8) {
                boolean z10 = i14 == 7;
                if (i14 != 7) {
                    i13 = C7478c.f30800B[i14];
                }
                z8 = z10;
            }
            int i15 = c7476a.f30790c;
            i8++;
            if (i15 != (i8 < arrayList.size() ? ((C7476a) arrayList.get(i8)).f30790c : length)) {
                if (i9 != -1 && !z9) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i9, i15, 33);
                    i9 = -1;
                } else if (i9 == -1 && z9) {
                    i9 = i15;
                }
                if (i10 != -1 && !z8) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i10, i15, 33);
                    i10 = -1;
                } else if (i10 == -1 && z8) {
                    i10 = i15;
                }
                if (i13 != i12) {
                    if (i12 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i11, i15, 33);
                    }
                    i12 = i13;
                    i11 = i15;
                }
            }
        }
        if (i9 != -1 && i9 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i9, length, 33);
        }
        if (i10 != -1 && i10 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
        }
        if (i11 != length && i12 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i11, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    /* renamed from: e */
    public final boolean m12990e() {
        return this.f30791a.isEmpty() && this.f30792b.isEmpty() && this.f30793c.length() == 0;
    }
}
