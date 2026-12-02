package p146R0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* renamed from: R0.x */
/* loaded from: classes.dex */
public final class C3746x {

    /* renamed from: a */
    public final CharSequence f13544a;

    /* renamed from: b */
    public final int f13545b;

    /* renamed from: c */
    public final TextPaint f13546c;

    /* renamed from: d */
    public final int f13547d;

    /* renamed from: e */
    public final TextDirectionHeuristic f13548e;

    /* renamed from: f */
    public final Layout.Alignment f13549f;

    /* renamed from: g */
    public final int f13550g;

    /* renamed from: h */
    public final TextUtils.TruncateAt f13551h;

    /* renamed from: i */
    public final int f13552i;

    /* renamed from: j */
    public final int f13553j;

    /* renamed from: k */
    public final boolean f13554k;

    /* renamed from: l */
    public final int f13555l;

    /* renamed from: m */
    public final int f13556m;

    /* renamed from: n */
    public final int f13557n;

    /* renamed from: o */
    public final int f13558o;

    public C3746x(CharSequence charSequence, int i8, TextPaint textPaint, int i9, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i10, TextUtils.TruncateAt truncateAt, int i11, int i12, boolean z8, int i13, int i14, int i15, int i16) {
        this.f13544a = charSequence;
        this.f13545b = i8;
        this.f13546c = textPaint;
        this.f13547d = i9;
        this.f13548e = textDirectionHeuristic;
        this.f13549f = alignment;
        this.f13550g = i10;
        this.f13551h = truncateAt;
        this.f13552i = i11;
        this.f13553j = i12;
        this.f13554k = z8;
        this.f13555l = i13;
        this.f13556m = i14;
        this.f13557n = i15;
        this.f13558o = i16;
        if (i8 < 0) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i8 < 0 || i8 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
    }
}
