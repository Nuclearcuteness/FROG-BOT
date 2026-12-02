package p323l;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.util.StateSet;
import p241b7.AbstractC6437i;
import p384s.AbstractC10819J;
import p384s.C10818I;
import p384s.C10833m;
import p392t.AbstractC10901a;

/* renamed from: l.b */
/* loaded from: classes3.dex */
public final class C9545b extends Drawable.ConstantState {

    /* renamed from: A */
    public boolean f40204A;

    /* renamed from: B */
    public ColorFilter f40205B;

    /* renamed from: C */
    public boolean f40206C;

    /* renamed from: D */
    public ColorStateList f40207D;

    /* renamed from: E */
    public PorterDuff.Mode f40208E;

    /* renamed from: F */
    public boolean f40209F;

    /* renamed from: G */
    public boolean f40210G;

    /* renamed from: H */
    public int[][] f40211H;

    /* renamed from: I */
    public C10833m f40212I;

    /* renamed from: J */
    public C10818I f40213J;

    /* renamed from: a */
    public final C9548e f40214a;

    /* renamed from: b */
    public Resources f40215b;

    /* renamed from: c */
    public int f40216c;

    /* renamed from: d */
    public int f40217d;

    /* renamed from: e */
    public int f40218e;

    /* renamed from: f */
    public SparseArray f40219f;

    /* renamed from: g */
    public Drawable[] f40220g;

    /* renamed from: h */
    public int f40221h;

    /* renamed from: i */
    public boolean f40222i;

    /* renamed from: j */
    public boolean f40223j;

    /* renamed from: k */
    public Rect f40224k;

    /* renamed from: l */
    public boolean f40225l;

    /* renamed from: m */
    public boolean f40226m;

    /* renamed from: n */
    public int f40227n;

    /* renamed from: o */
    public int f40228o;

    /* renamed from: p */
    public int f40229p;

    /* renamed from: q */
    public int f40230q;

    /* renamed from: r */
    public boolean f40231r;

    /* renamed from: s */
    public int f40232s;

    /* renamed from: t */
    public boolean f40233t;

    /* renamed from: u */
    public boolean f40234u;

    /* renamed from: v */
    public boolean f40235v;

    /* renamed from: w */
    public boolean f40236w;

    /* renamed from: x */
    public int f40237x;

    /* renamed from: y */
    public int f40238y;

    /* renamed from: z */
    public int f40239z;

    public C9545b(C9545b c9545b, C9548e c9548e, Resources resources) {
        Object obj = null;
        this.f40222i = false;
        this.f40225l = false;
        this.f40236w = true;
        this.f40238y = 0;
        this.f40239z = 0;
        this.f40214a = c9548e;
        this.f40215b = resources != null ? resources : c9545b != null ? c9545b.f40215b : null;
        int i8 = c9545b != null ? c9545b.f40216c : 0;
        int i9 = AbstractC9549f.f40252y;
        i8 = resources != null ? resources.getDisplayMetrics().densityDpi : i8;
        i8 = i8 == 0 ? 160 : i8;
        this.f40216c = i8;
        if (c9545b != null) {
            this.f40217d = c9545b.f40217d;
            this.f40218e = c9545b.f40218e;
            this.f40234u = true;
            this.f40235v = true;
            this.f40222i = c9545b.f40222i;
            this.f40225l = c9545b.f40225l;
            this.f40236w = c9545b.f40236w;
            this.f40237x = c9545b.f40237x;
            this.f40238y = c9545b.f40238y;
            this.f40239z = c9545b.f40239z;
            this.f40204A = c9545b.f40204A;
            this.f40205B = c9545b.f40205B;
            this.f40206C = c9545b.f40206C;
            this.f40207D = c9545b.f40207D;
            this.f40208E = c9545b.f40208E;
            this.f40209F = c9545b.f40209F;
            this.f40210G = c9545b.f40210G;
            if (c9545b.f40216c == i8) {
                if (c9545b.f40223j) {
                    this.f40224k = c9545b.f40224k != null ? new Rect(c9545b.f40224k) : null;
                    this.f40223j = true;
                }
                if (c9545b.f40226m) {
                    this.f40227n = c9545b.f40227n;
                    this.f40228o = c9545b.f40228o;
                    this.f40229p = c9545b.f40229p;
                    this.f40230q = c9545b.f40230q;
                    this.f40226m = true;
                }
            }
            if (c9545b.f40231r) {
                this.f40232s = c9545b.f40232s;
                this.f40231r = true;
            }
            if (c9545b.f40233t) {
                this.f40233t = true;
            }
            Drawable[] drawableArr = c9545b.f40220g;
            this.f40220g = new Drawable[drawableArr.length];
            this.f40221h = c9545b.f40221h;
            SparseArray sparseArray = c9545b.f40219f;
            if (sparseArray != null) {
                this.f40219f = sparseArray.clone();
            } else {
                this.f40219f = new SparseArray(this.f40221h);
            }
            int i10 = this.f40221h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f40219f.put(i11, constantState);
                    } else {
                        this.f40220g[i11] = drawableArr[i11];
                    }
                }
            }
        } else {
            this.f40220g = new Drawable[10];
            this.f40221h = 0;
        }
        if (c9545b != null) {
            this.f40211H = c9545b.f40211H;
        } else {
            this.f40211H = new int[this.f40220g.length][];
        }
        if (c9545b != null) {
            this.f40212I = c9545b.f40212I;
            this.f40213J = c9545b.f40213J;
        } else {
            this.f40212I = new C10833m(obj);
            this.f40213J = new C10818I(0);
        }
    }

    /* renamed from: a */
    public final int m15815a(Drawable drawable) {
        int i8 = this.f40221h;
        if (i8 >= this.f40220g.length) {
            int i9 = i8 + 10;
            Drawable[] drawableArr = new Drawable[i9];
            Drawable[] drawableArr2 = this.f40220g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i8);
            }
            this.f40220g = drawableArr;
            int[][] iArr = new int[i9][];
            System.arraycopy(this.f40211H, 0, iArr, 0, i8);
            this.f40211H = iArr;
        }
        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.f40214a);
        this.f40220g[i8] = drawable;
        this.f40221h++;
        this.f40218e = drawable.getChangingConfigurations() | this.f40218e;
        this.f40231r = false;
        this.f40233t = false;
        this.f40224k = null;
        this.f40223j = false;
        this.f40226m = false;
        this.f40234u = false;
        return i8;
    }

    /* renamed from: b */
    public final void m15816b() {
        this.f40226m = true;
        m15817c();
        int i8 = this.f40221h;
        Drawable[] drawableArr = this.f40220g;
        this.f40228o = -1;
        this.f40227n = -1;
        this.f40230q = 0;
        this.f40229p = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            Drawable drawable = drawableArr[i9];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.f40227n) {
                this.f40227n = intrinsicWidth;
            }
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicHeight > this.f40228o) {
                this.f40228o = intrinsicHeight;
            }
            int minimumWidth = drawable.getMinimumWidth();
            if (minimumWidth > this.f40229p) {
                this.f40229p = minimumWidth;
            }
            int minimumHeight = drawable.getMinimumHeight();
            if (minimumHeight > this.f40230q) {
                this.f40230q = minimumHeight;
            }
        }
    }

    /* renamed from: c */
    public final void m15817c() {
        SparseArray sparseArray = this.f40219f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                int keyAt = this.f40219f.keyAt(i8);
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f40219f.valueAt(i8);
                Drawable[] drawableArr = this.f40220g;
                Drawable newDrawable = constantState.newDrawable(this.f40215b);
                if (Build.VERSION.SDK_INT >= 23) {
                    AbstractC6437i.m11023M(newDrawable, this.f40237x);
                }
                Drawable mutate = newDrawable.mutate();
                mutate.setCallback(this.f40214a);
                drawableArr[keyAt] = mutate;
            }
            this.f40219f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        int i8 = this.f40221h;
        Drawable[] drawableArr = this.f40220g;
        for (int i9 = 0; i9 < i8; i9++) {
            Drawable drawable = drawableArr[i9];
            if (drawable == null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f40219f.get(i9);
                if (constantState != null && constantState.canApplyTheme()) {
                    return true;
                }
            } else if (drawable.canApplyTheme()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final Drawable m15818d(int i8) {
        int indexOfKey;
        Drawable drawable = this.f40220g[i8];
        if (drawable != null) {
            return drawable;
        }
        SparseArray sparseArray = this.f40219f;
        if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i8)) < 0) {
            return null;
        }
        Drawable newDrawable = ((Drawable.ConstantState) this.f40219f.valueAt(indexOfKey)).newDrawable(this.f40215b);
        if (Build.VERSION.SDK_INT >= 23) {
            AbstractC6437i.m11023M(newDrawable, this.f40237x);
        }
        Drawable mutate = newDrawable.mutate();
        mutate.setCallback(this.f40214a);
        this.f40220g[i8] = mutate;
        this.f40219f.removeAt(indexOfKey);
        if (this.f40219f.size() == 0) {
            this.f40219f = null;
        }
        return mutate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* renamed from: e */
    public final int m15819e(int i8) {
        ?? r52;
        if (i8 < 0) {
            return 0;
        }
        C10818I c10818i = this.f40213J;
        int i9 = 0;
        int m17734a = AbstractC10901a.m17734a(c10818i.f46029p, i8, c10818i.f46027n);
        if (m17734a >= 0 && (r52 = c10818i.f46028o[m17734a]) != AbstractC10819J.f46030a) {
            i9 = r52;
        }
        return i9.intValue();
    }

    /* renamed from: f */
    public final int m15820f(int[] iArr) {
        int[][] iArr2 = this.f40211H;
        int i8 = this.f40221h;
        for (int i9 = 0; i9 < i8; i9++) {
            if (StateSet.stateSetMatches(iArr2[i9], iArr)) {
                return i9;
            }
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f40217d | this.f40218e;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C9548e(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C9548e(this, resources);
    }
}
