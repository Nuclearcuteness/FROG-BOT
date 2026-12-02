package p132P3;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p241b7.AbstractC6437i;
import p325l1.AbstractC9554b;
import p325l1.AbstractC9563k;
import p384s.C10825e;

/* renamed from: P3.e */
/* loaded from: classes3.dex */
public final class C3497e extends AbstractC3500h implements Animatable {

    /* renamed from: o */
    public final Context f12696o;

    /* renamed from: p */
    public final C3494b f12697p = new C3494b(0, this);

    /* renamed from: n */
    public final C3495c f12695n = new C3495c();

    public C3497e(Context context) {
        this.f12696o = context;
    }

    /* renamed from: a */
    public static C3497e m6497a(Context context, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        C3497e c3497e = new C3497e(context);
        c3497e.inflate(resources, xmlResourceParser, attributeSet, theme);
        return c3497e;
    }

    @Override // p132P3.AbstractC3500h, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C3495c c3495c = this.f12695n;
        c3495c.f12690a.draw(canvas);
        if (c3495c.f12691b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getAlpha() : this.f12695n.f12690a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f12695n.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getColorFilter() : this.f12695n.f12690a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f12700m == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C3496d(this.f12700m.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f12695n.f12690a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f12695n.f12690a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.getOpacity() : this.f12695n.f12690a.getOpacity();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x017b, code lost:
    
        if (r8.f12691b != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x017d, code lost:
    
        r8.f12691b = new android.animation.AnimatorSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0184, code lost:
    
        r8.f12691b.playTogether(r8.f12692c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x018b, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        XmlResourceParser animation;
        Animator m6492a;
        C3509q c3509q;
        int next;
        C3509q c3509q2;
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            C3495c c3495c = this.f12695n;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray m15841g = AbstractC9554b.m15841g(resources, theme, attributeSet, AbstractC3493a.f12681e);
                    int resourceId = m15841g.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = C3509q.f12755v;
                        if (Build.VERSION.SDK_INT >= 24) {
                            c3509q = new C3509q();
                            ThreadLocal threadLocal = AbstractC9563k.f40295a;
                            c3509q.f12700m = resources.getDrawable(resourceId, theme);
                            new C3508p(c3509q.f12700m.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                c3509q = C3509q.m6502a(resources, xml, asAttributeSet, theme);
                            } catch (IOException e3) {
                                Log.e("VectorDrawableCompat", "parser error", e3);
                                c3509q = null;
                                c3509q.f12760r = false;
                                c3509q.setCallback(this.f12697p);
                                c3509q2 = c3495c.f12690a;
                                if (c3509q2 != null) {
                                }
                                c3495c.f12690a = c3509q;
                                m15841g.recycle();
                                eventType = xmlPullParser.next();
                            } catch (XmlPullParserException e8) {
                                Log.e("VectorDrawableCompat", "parser error", e8);
                                c3509q = null;
                                c3509q.f12760r = false;
                                c3509q.setCallback(this.f12697p);
                                c3509q2 = c3495c.f12690a;
                                if (c3509q2 != null) {
                                }
                                c3495c.f12690a = c3509q;
                                m15841g.recycle();
                                eventType = xmlPullParser.next();
                            }
                        }
                        c3509q.f12760r = false;
                        c3509q.setCallback(this.f12697p);
                        c3509q2 = c3495c.f12690a;
                        if (c3509q2 != null) {
                            c3509q2.setCallback(null);
                        }
                        c3495c.f12690a = c3509q;
                    }
                    m15841g.recycle();
                } else {
                    XmlResourceParser xmlResourceParser = null;
                    if ("target".equals(name)) {
                        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AbstractC3493a.f12682f);
                        String string = obtainAttributes.getString(0);
                        int resourceId2 = obtainAttributes.getResourceId(1, 0);
                        if (resourceId2 != 0) {
                            Context context = this.f12696o;
                            if (context == null) {
                                obtainAttributes.recycle();
                                throw new IllegalStateException("Context can't be null when inflating animators");
                            }
                            if (Build.VERSION.SDK_INT >= 24) {
                                m6492a = AnimatorInflater.loadAnimator(context, resourceId2);
                            } else {
                                Resources resources2 = context.getResources();
                                Resources.Theme theme2 = context.getTheme();
                                try {
                                    try {
                                        animation = resources2.getAnimation(resourceId2);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                    try {
                                        m6492a = AbstractC3493a.m6492a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                        animation.close();
                                    } catch (IOException e9) {
                                        e = e9;
                                        Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException.initCause(e);
                                        throw notFoundException;
                                    } catch (XmlPullParserException e10) {
                                        e = e10;
                                        Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                        notFoundException2.initCause(e);
                                        throw notFoundException2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        xmlResourceParser = animation;
                                        if (xmlResourceParser != null) {
                                            xmlResourceParser.close();
                                        }
                                        throw th;
                                    }
                                } catch (IOException e11) {
                                    e = e11;
                                } catch (XmlPullParserException e12) {
                                    e = e12;
                                }
                            }
                            m6492a.setTarget(c3495c.f12690a.f12756n.f12743b.f12741o.get(string));
                            if (c3495c.f12692c == null) {
                                c3495c.f12692c = new ArrayList();
                                c3495c.f12693d = new C10825e(0);
                            }
                            c3495c.f12692c.add(m6492a);
                            c3495c.f12693d.put(m6492a, string);
                        }
                        obtainAttributes.recycle();
                    } else {
                        continue;
                    }
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.isAutoMirrored() : this.f12695n.f12690a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f12700m;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f12695n.f12691b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.isStateful() : this.f12695n.f12690a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f12695n.f12690a.setBounds(rect);
        }
    }

    @Override // p132P3.AbstractC3500h, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i8) {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.setLevel(i8) : this.f12695n.f12690a.setLevel(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f12700m;
        return drawable != null ? drawable.setState(iArr) : this.f12695n.f12690a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setAlpha(i8);
        } else {
            this.f12695n.f12690a.setAlpha(i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setAutoMirrored(z8);
        } else {
            this.f12695n.f12690a.setAutoMirrored(z8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f12695n.f12690a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i8) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            AbstractC6437i.m11025O(drawable, i8);
        } else {
            this.f12695n.f12690a.setTint(i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f12695n.f12690a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f12695n.f12690a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            return drawable.setVisible(z8, z9);
        }
        this.f12695n.f12690a.setVisible(z8, z9);
        return super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C3495c c3495c = this.f12695n;
        if (c3495c.f12691b.isStarted()) {
            return;
        }
        c3495c.f12691b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f12700m;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f12695n.f12691b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
