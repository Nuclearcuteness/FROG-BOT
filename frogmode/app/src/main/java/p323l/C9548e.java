package p323l;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import org.xmlpull.v1.XmlPullParserException;
import p132P3.C3497e;
import p132P3.C3509q;
import p244c1.AbstractC6456k;
import p325l1.AbstractC9554b;
import p332m.AbstractC10095a;
import p332m.AbstractC10096b;
import p343n1.InterfaceC10267b;
import p358p.C10404M0;

/* renamed from: l.e */
/* loaded from: classes3.dex */
public final class C9548e extends AbstractC9549f implements InterfaceC10267b {

    /* renamed from: A */
    public boolean f40245A;

    /* renamed from: B */
    public C9545b f40246B;

    /* renamed from: C */
    public AbstractC6456k f40247C;

    /* renamed from: D */
    public int f40248D;

    /* renamed from: E */
    public int f40249E;

    /* renamed from: F */
    public boolean f40250F;

    /* renamed from: z */
    public C9545b f40251z;

    public C9548e(C9545b c9545b, Resources resources) {
        this.f40257q = 255;
        this.f40259s = -1;
        this.f40248D = -1;
        this.f40249E = -1;
        mo15822d(new C9545b(c9545b, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0259, code lost:
    
        r4.onStateChange(r4.getState());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0260, code lost:
    
        return r4;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9548e m15821e(Context context, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int next;
        int next2;
        String name = xmlResourceParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        Drawable drawable = null;
        C9548e c9548e = new C9548e(null, null);
        TypedArray m15841g = AbstractC9554b.m15841g(resources, theme, attributeSet, AbstractC10096b.f43255a);
        int i8 = 1;
        c9548e.setVisible(m15841g.getBoolean(1, true), true);
        C9545b c9545b = c9548e.f40246B;
        c9545b.f40217d |= AbstractC10095a.m16029b(m15841g);
        int i9 = 2;
        c9545b.f40222i = m15841g.getBoolean(2, c9545b.f40222i);
        int i10 = 3;
        c9545b.f40225l = m15841g.getBoolean(3, c9545b.f40225l);
        int i11 = 4;
        c9545b.f40238y = m15841g.getInt(4, c9545b.f40238y);
        c9545b.f40239z = m15841g.getInt(5, c9545b.f40239z);
        boolean z8 = false;
        c9548e.setDither(m15841g.getBoolean(0, c9545b.f40236w));
        C9545b c9545b2 = c9548e.f40253m;
        if (resources != null) {
            c9545b2.f40215b = resources;
            int i12 = resources.getDisplayMetrics().densityDpi;
            if (i12 == 0) {
                i12 = 160;
            }
            int i13 = c9545b2.f40216c;
            c9545b2.f40216c = i12;
            if (i13 != i12) {
                c9545b2.f40226m = false;
                c9545b2.f40223j = false;
            }
        } else {
            c9545b2.getClass();
        }
        m15841g.recycle();
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next3 = xmlResourceParser.next();
            if (next3 == i8 || ((depth = xmlResourceParser.getDepth()) < depth2 && next3 == i10)) {
                break;
            }
            if (next3 == i9 && depth <= depth2) {
                if (xmlResourceParser.getName().equals("item")) {
                    TypedArray m15841g2 = AbstractC9554b.m15841g(resources, theme, attributeSet, AbstractC10096b.f43256b);
                    int resourceId = m15841g2.getResourceId(z8 ? 1 : 0, z8 ? 1 : 0);
                    int resourceId2 = m15841g2.getResourceId(i8, -1);
                    Drawable m16683f = resourceId2 > 0 ? C10404M0.m16676d().m16683f(context, resourceId2) : drawable;
                    m15841g2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i14 = 0;
                    for (int i15 = 0; i15 < attributeCount; i15++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i15);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i16 = i14 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i15, z8)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i14] = attributeNameResource;
                            i14 = i16;
                        }
                    }
                    int[] trimStateSet = StateSet.trimStateSet(iArr, i14);
                    if (m16683f == null) {
                        do {
                            next = xmlResourceParser.next();
                        } while (next == i11);
                        if (next != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        m16683f = xmlResourceParser.getName().equals("vector") ? C3509q.m6502a(resources, xmlResourceParser, attributeSet, theme) : AbstractC10095a.m16028a(resources, xmlResourceParser, attributeSet, theme);
                    }
                    if (m16683f == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    C9545b c9545b3 = c9548e.f40246B;
                    int m15815a = c9545b3.m15815a(m16683f);
                    c9545b3.f40211H[m15815a] = trimStateSet;
                    c9545b3.f40213J.m17380e(m15815a, Integer.valueOf(resourceId));
                } else if (xmlResourceParser.getName().equals("transition")) {
                    TypedArray m15841g3 = AbstractC9554b.m15841g(resources, theme, attributeSet, AbstractC10096b.f43257c);
                    int resourceId3 = m15841g3.getResourceId(2, -1);
                    int resourceId4 = m15841g3.getResourceId(1, -1);
                    int resourceId5 = m15841g3.getResourceId(z8 ? 1 : 0, -1);
                    Drawable m16683f2 = resourceId5 > 0 ? C10404M0.m16676d().m16683f(context, resourceId5) : null;
                    boolean z9 = m15841g3.getBoolean(3, z8);
                    m15841g3.recycle();
                    if (m16683f2 == null) {
                        do {
                            next2 = xmlResourceParser.next();
                        } while (next2 == i11);
                        if (next2 != 2) {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                        m16683f2 = xmlResourceParser.getName().equals("animated-vector") ? C3497e.m6497a(context, resources, xmlResourceParser, attributeSet, theme) : AbstractC10095a.m16028a(resources, xmlResourceParser, attributeSet, theme);
                    }
                    if (m16683f2 == null) {
                        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    if (resourceId3 == -1 || resourceId4 == -1) {
                        break;
                    }
                    C9545b c9545b4 = c9548e.f40246B;
                    int m15815a2 = c9545b4.m15815a(m16683f2);
                    long j8 = resourceId3;
                    long j9 = resourceId4;
                    long j10 = (j8 << 32) | j9;
                    long j11 = z9 ? 8589934592L : 0L;
                    long j12 = m15815a2;
                    c9545b4.f40212I.m17390a(j10, Long.valueOf(j12 | j11));
                    if (z9) {
                        c9545b4.f40212I.m17390a((j9 << 32) | j8, Long.valueOf(j12 | 4294967296L | j11));
                    }
                    drawable = null;
                    i8 = 1;
                    z8 = false;
                    i9 = 2;
                    i10 = 3;
                    i11 = 4;
                }
                drawable = null;
                i8 = 1;
                i9 = 2;
                i10 = 3;
            }
        }
        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    @Override // p323l.AbstractC9549f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // p323l.AbstractC9549f
    /* renamed from: d */
    public final void mo15822d(C9545b c9545b) {
        this.f40253m = c9545b;
        int i8 = this.f40259s;
        if (i8 >= 0) {
            Drawable m15818d = c9545b.m15818d(i8);
            this.f40255o = m15818d;
            if (m15818d != null) {
                m15825b(m15818d);
            }
        }
        this.f40256p = null;
        this.f40251z = c9545b;
        this.f40246B = c9545b;
    }

    /* renamed from: f */
    public final Drawable m15823f() {
        if (!this.f40245A) {
            super.mutate();
            C9545b c9545b = this.f40251z;
            c9545b.f40212I = c9545b.f40212I.clone();
            c9545b.f40213J = c9545b.f40213J.clone();
            this.f40245A = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // p323l.AbstractC9549f, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC6456k abstractC6456k = this.f40247C;
        if (abstractC6456k != null) {
            abstractC6456k.mo11144B();
            this.f40247C = null;
            m15826c(this.f40248D);
            this.f40248D = -1;
            this.f40249E = -1;
        }
    }

    @Override // p323l.AbstractC9549f, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f40250F) {
            m15823f();
            C9545b c9545b = this.f40246B;
            c9545b.f40212I = c9545b.f40212I.clone();
            c9545b.f40213J = c9545b.f40213J.clone();
            this.f40250F = true;
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
    
        if (m15826c(r1) != false) goto L45;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStateChange(int[] iArr) {
        AbstractC6456k c9544a;
        C9545b c9545b = this.f40246B;
        int m15820f = c9545b.m15820f(iArr);
        if (m15820f < 0) {
            m15820f = c9545b.m15820f(StateSet.WILD_CARD);
        }
        int i8 = this.f40259s;
        if (m15820f != i8) {
            AbstractC6456k abstractC6456k = this.f40247C;
            if (abstractC6456k != null) {
                if (m15820f != this.f40248D) {
                    if (m15820f == this.f40249E && abstractC6456k.mo11145i()) {
                        abstractC6456k.mo11146t();
                        this.f40248D = this.f40249E;
                        this.f40249E = m15820f;
                    } else {
                        i8 = this.f40248D;
                        abstractC6456k.mo11144B();
                    }
                }
                r2 = true;
            }
            this.f40247C = null;
            this.f40249E = -1;
            this.f40248D = -1;
            C9545b c9545b2 = this.f40246B;
            int m15819e = c9545b2.m15819e(i8);
            int m15819e2 = c9545b2.m15819e(m15820f);
            if (m15819e2 != 0 && m15819e != 0) {
                long j8 = m15819e2 | (m15819e << 32);
                int longValue = (int) ((Long) c9545b2.f40212I.m17394e(j8)).longValue();
                if (longValue >= 0) {
                    boolean z8 = (((Long) c9545b2.f40212I.m17394e(j8)).longValue() & 8589934592L) != 0;
                    m15826c(longValue);
                    Object obj = this.f40255o;
                    if (obj instanceof AnimationDrawable) {
                        c9544a = new C9546c((AnimationDrawable) obj, (((Long) c9545b2.f40212I.m17394e(j8)).longValue() & 4294967296L) != 0, z8);
                    } else if (obj instanceof C3497e) {
                        c9544a = new C9544a((C3497e) obj, 1);
                    } else if (obj instanceof Animatable) {
                        c9544a = new C9544a((Animatable) obj, 0);
                    }
                    c9544a.mo11143A();
                    this.f40247C = c9544a;
                    this.f40249E = i8;
                    this.f40248D = m15820f;
                    r2 = true;
                }
            }
        }
        Drawable drawable = this.f40255o;
        return drawable != null ? drawable.setState(iArr) | r2 : r2;
    }

    @Override // p323l.AbstractC9549f, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        AbstractC6456k abstractC6456k = this.f40247C;
        if (abstractC6456k != null && (visible || z9)) {
            if (z8) {
                abstractC6456k.mo11143A();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }
}
