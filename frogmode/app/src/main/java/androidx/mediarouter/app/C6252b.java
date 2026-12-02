package androidx.mediarouter.app;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaRouter2;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.anilili.MainActivity;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.Iterator;
import p071I1.AbstractC1675M;
import p071I1.C1688a;
import p071I1.C1713x;
import p181V1.AbstractC4881d;
import p194W5.AbstractC5427e;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6537b;
import p303j.AbstractDialogC8879w;
import p341n.C10231c;
import p394t1.AbstractC10914J;
import p428x3.AbstractC11890a;
import p436y3.C12066A;
import p436y3.C12068C;
import p436y3.C12073H;
import p436y3.C12104p;
import p436y3.C12112x;

/* renamed from: androidx.mediarouter.app.b */
/* loaded from: classes3.dex */
public final class C6252b extends View {

    /* renamed from: B */
    public static final SparseArray f25097B = new SparseArray(2);

    /* renamed from: C */
    public static final int[] f25098C = {R.attr.state_checked};

    /* renamed from: D */
    public static final int[] f25099D = {R.attr.state_checkable};

    /* renamed from: A */
    public boolean f25100A;

    /* renamed from: m */
    public final C12068C f25101m;

    /* renamed from: n */
    public final C6239F f25102n;

    /* renamed from: o */
    public C12104p f25103o;

    /* renamed from: p */
    public C6271u f25104p;

    /* renamed from: q */
    public boolean f25105q;

    /* renamed from: r */
    public boolean f25106r;

    /* renamed from: s */
    public AsyncTaskC6251a f25107s;

    /* renamed from: t */
    public Drawable f25108t;

    /* renamed from: u */
    public int f25109u;

    /* renamed from: v */
    public int f25110v;

    /* renamed from: w */
    public int f25111w;

    /* renamed from: x */
    public final ColorStateList f25112x;

    /* renamed from: y */
    public final int f25113y;

    /* renamed from: z */
    public final int f25114z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6252b(C10231c c10231c) {
        super(r8 != 0 ? new ContextThemeWrapper(r0, r8) : r0, null, com.frogmode.skeleton.R.attr.mediaRouteButtonStyle);
        Drawable.ConstantState constantState;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(c10231c, AbstractC4881d.m8071E(c10231c));
        int m8073G = AbstractC4881d.m8073G(contextThemeWrapper, com.frogmode.skeleton.R.attr.mediaRouteTheme);
        this.f25103o = C12104p.f51059c;
        this.f25104p = C6271u.f25239a;
        Context context = getContext();
        int[] iArr = AbstractC11890a.f50268a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, com.frogmode.skeleton.R.attr.mediaRouteButtonStyle, 0);
        AbstractC10914J.m17773g(this, context, iArr, null, obtainStyledAttributes, com.frogmode.skeleton.R.attr.mediaRouteButtonStyle);
        if (isInEditMode()) {
            this.f25101m = null;
            this.f25102n = null;
            this.f25108t = AbstractC6537b.m11485D(context, obtainStyledAttributes.getResourceId(3, 0));
            return;
        }
        this.f25101m = C12068C.m19245d(context);
        this.f25102n = new C6239F(this, 1);
        C12066A m19248g = C12068C.m19248g();
        int i8 = !m19248g.m19227d() ? m19248g.f50914h : 0;
        this.f25111w = i8;
        this.f25110v = i8;
        this.f25112x = obtainStyledAttributes.getColorStateList(4);
        this.f25113y = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f25114z = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        int resourceId = obtainStyledAttributes.getResourceId(3, 0);
        this.f25109u = obtainStyledAttributes.getResourceId(2, 0);
        obtainStyledAttributes.recycle();
        int i9 = this.f25109u;
        SparseArray sparseArray = f25097B;
        if (i9 != 0 && (constantState = (Drawable.ConstantState) sparseArray.get(i9)) != null) {
            setRemoteIndicatorDrawable(constantState.newDrawable());
        }
        if (this.f25108t == null) {
            if (resourceId != 0) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) sparseArray.get(resourceId);
                if (constantState2 != null) {
                    setRemoteIndicatorDrawableInternal(constantState2.newDrawable());
                } else {
                    AsyncTaskC6251a asyncTaskC6251a = new AsyncTaskC6251a(this, resourceId, getContext());
                    this.f25107s = asyncTaskC6251a;
                    asyncTaskC6251a.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
                }
            } else {
                m10647a();
            }
        }
        m10650d();
        setClickable(true);
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private AbstractC1675M getFragmentManager() {
        Activity activity = getActivity();
        if (activity instanceof MainActivity) {
            return ((C1713x) ((MainActivity) activity).f26528G.f990n).f6095q;
        }
        return null;
    }

    /* renamed from: a */
    public final void m10647a() {
        if (this.f25109u > 0) {
            AsyncTaskC6251a asyncTaskC6251a = this.f25107s;
            if (asyncTaskC6251a != null) {
                asyncTaskC6251a.cancel(false);
            }
            AsyncTaskC6251a asyncTaskC6251a2 = new AsyncTaskC6251a(this, this.f25109u, getContext());
            this.f25107s = asyncTaskC6251a2;
            this.f25109u = 0;
            asyncTaskC6251a2.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: b */
    public final void m10648b() {
        this.f25101m.getClass();
        C12066A m19248g = C12068C.m19248g();
        int i8 = !m19248g.m19227d() ? m19248g.f50914h : 0;
        if (this.f25111w != i8) {
            this.f25111w = i8;
            m10650d();
            refreshDrawableState();
        }
        if (i8 == 1) {
            m10647a();
        }
    }

    /* renamed from: c */
    public final boolean m10649c() {
        AbstractC1675M fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            throw new IllegalStateException("The activity must be a subclass of FragmentActivity");
        }
        this.f25101m.getClass();
        if (C12068C.m19248g().m19227d()) {
            if (fragmentManager.m3618D("android.support.v7.mediarouter:MediaRouteChooserDialogFragment") != null) {
                Log.w("MediaRouteButton", "showDialog(): Route chooser dialog already showing!");
                return false;
            }
            C6256f mo10684a = this.f25104p.mo10684a();
            C12104p c12104p = this.f25103o;
            if (c12104p == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            mo10684a.m10655F();
            if (!mo10684a.f25143x0.equals(c12104p)) {
                mo10684a.f25143x0 = c12104p;
                Bundle bundle = mo10684a.f6079r;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("selector", c12104p.f51060a);
                mo10684a.m3747D(bundle);
                AbstractDialogC8879w abstractDialogC8879w = mo10684a.f25142w0;
                if (abstractDialogC8879w != null) {
                    if (mo10684a.f25141v0) {
                        ((DialogC6234A) abstractDialogC8879w).m10614j(c12104p);
                    } else {
                        ((DialogC6255e) abstractDialogC8879w).m10653k(c12104p);
                    }
                }
            }
            C1688a c1688a = new C1688a(fragmentManager);
            c1688a.m3710f(0, mo10684a, "android.support.v7.mediarouter:MediaRouteChooserDialogFragment");
            c1688a.m3709e(true, true);
            return true;
        }
        if (fragmentManager.m3618D("android.support.v7.mediarouter:MediaRouteControllerDialogFragment") != null) {
            Log.w("MediaRouteButton", "showDialog(): Route controller dialog already showing!");
            return false;
        }
        C6270t mo10685b = this.f25104p.mo10685b();
        C12104p c12104p2 = this.f25103o;
        if (c12104p2 == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (mo10685b.f25238x0 == null) {
            Bundle bundle2 = mo10685b.f6079r;
            if (bundle2 != null) {
                mo10685b.f25238x0 = C12104p.m19329b(bundle2.getBundle("selector"));
            }
            if (mo10685b.f25238x0 == null) {
                mo10685b.f25238x0 = C12104p.f51059c;
            }
        }
        if (!mo10685b.f25238x0.equals(c12104p2)) {
            mo10685b.f25238x0 = c12104p2;
            Bundle bundle3 = mo10685b.f6079r;
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            bundle3.putBundle("selector", c12104p2.f51060a);
            mo10685b.m3747D(bundle3);
            AbstractDialogC8879w abstractDialogC8879w2 = mo10685b.f25237w0;
            if (abstractDialogC8879w2 != null && mo10685b.f25236v0) {
                ((DialogC6247N) abstractDialogC8879w2).m10639l(c12104p2);
            }
        }
        C1688a c1688a2 = new C1688a(fragmentManager);
        c1688a2.m3710f(0, mo10685b, "android.support.v7.mediarouter:MediaRouteControllerDialogFragment");
        c1688a2.m3709e(true, true);
        return true;
    }

    /* renamed from: d */
    public final void m10650d() {
        int i8 = this.f25111w;
        String string = getContext().getString(i8 != 1 ? i8 != 2 ? com.frogmode.skeleton.R.string.mr_cast_button_disconnected : com.frogmode.skeleton.R.string.mr_cast_button_connected : com.frogmode.skeleton.R.string.mr_cast_button_connecting);
        setContentDescription(string);
        if (!this.f25100A || TextUtils.isEmpty(string)) {
            string = null;
        }
        AbstractC6689e.m11953V(this, string);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.f25108t != null) {
            this.f25108t.setState(getDrawableState());
            if (this.f25108t.getCurrent() instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) this.f25108t.getCurrent();
                int i8 = this.f25111w;
                if (i8 == 1 || this.f25110v != i8) {
                    if (!animationDrawable.isRunning()) {
                        animationDrawable.start();
                    }
                } else if (i8 == 2 && !animationDrawable.isRunning()) {
                    animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
                }
            }
            invalidate();
        }
        this.f25110v = this.f25111w;
    }

    public C6271u getDialogFactory() {
        return this.f25104p;
    }

    public C12104p getRouteSelector() {
        return this.f25103o;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f25108t;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        this.f25105q = true;
        if (!this.f25103o.m19332d()) {
            this.f25101m.m19252a(this.f25103o, this.f25102n, 0);
        }
        m10648b();
    }

    @Override // android.view.View
    public final int[] onCreateDrawableState(int i8) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i8 + 1);
        if (this.f25101m != null && !this.f25106r) {
            int i9 = this.f25111w;
            if (i9 == 1) {
                View.mergeDrawableStates(onCreateDrawableState, f25099D);
                return onCreateDrawableState;
            }
            if (i9 == 2) {
                View.mergeDrawableStates(onCreateDrawableState, f25098C);
                return onCreateDrawableState;
            }
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.f25105q = false;
            if (!this.f25103o.m19332d()) {
                this.f25101m.m19253j(this.f25102n);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f25108t != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            int intrinsicWidth = this.f25108t.getIntrinsicWidth();
            int intrinsicHeight = this.f25108t.getIntrinsicHeight();
            int i8 = (((width - paddingLeft) - intrinsicWidth) / 2) + paddingLeft;
            int i9 = (((height - paddingTop) - intrinsicHeight) / 2) + paddingTop;
            this.f25108t.setBounds(i8, i9, intrinsicWidth + i8, intrinsicHeight + i9);
            this.f25108t.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i8, int i9) {
        int i10;
        int size = View.MeasureSpec.getSize(i8);
        int size2 = View.MeasureSpec.getSize(i9);
        int mode = View.MeasureSpec.getMode(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        Drawable drawable = this.f25108t;
        int i11 = 0;
        if (drawable != null) {
            i10 = getPaddingRight() + getPaddingLeft() + drawable.getIntrinsicWidth();
        } else {
            i10 = 0;
        }
        int max = Math.max(this.f25113y, i10);
        Drawable drawable2 = this.f25108t;
        if (drawable2 != null) {
            i11 = getPaddingBottom() + getPaddingTop() + drawable2.getIntrinsicHeight();
        }
        int max2 = Math.max(this.f25114z, i11);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, max);
        } else if (mode != 1073741824) {
            size = max;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, max2);
        } else if (mode2 != 1073741824) {
            size2 = max2;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
    
        if (r2 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00a4, code lost:
    
        if (p194W5.AbstractC5427e.m8905R(r2) != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performClick() {
        boolean m10649c;
        boolean m8905R;
        ApplicationInfo applicationInfo;
        boolean z8;
        boolean z9;
        ApplicationInfo applicationInfo2;
        boolean performClick = super.performClick();
        if (!performClick) {
            playSoundEffect(0);
        }
        m10647a();
        if (this.f25105q) {
            this.f25101m.getClass();
            C12068C.m19243b();
            C12112x m19244c = C12068C.m19244c();
            C12073H c12073h = m19244c == null ? null : m19244c.f51096q;
            if (c12073h != null) {
                if (c12073h.f50935b) {
                    if (C12068C.f50929c == null ? false : C12068C.m19244c().m19341f()) {
                        Context context = getContext();
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 34) {
                            if (i8 >= 30) {
                                MediaRouter2 m10645a = AbstractC6249P.m10645a(context);
                                if (i8 >= 34) {
                                    m8905R = AbstractC6250Q.m10646a(m10645a);
                                    if (!m8905R) {
                                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                                            Intent putExtra = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268468224).putExtra("EXTRA_CONNECTION_ONLY", true).putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
                                            Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(putExtra, 0).iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z9 = false;
                                                    break;
                                                }
                                                ActivityInfo activityInfo = it.next().activityInfo;
                                                if (activityInfo != null && (applicationInfo2 = activityInfo.applicationInfo) != null && (applicationInfo2.flags & 129) != 0) {
                                                    context.startActivity(putExtra);
                                                    z9 = true;
                                                    break;
                                                }
                                            }
                                        }
                                        z8 = false;
                                        if (z8) {
                                            m10649c = true;
                                        }
                                    }
                                    z8 = true;
                                    if (z8) {
                                    }
                                }
                            }
                            m8905R = false;
                            if (!m8905R) {
                            }
                            z8 = true;
                            if (z8) {
                            }
                        } else if (i8 >= 31) {
                            Intent putExtra2 = new Intent().setAction("com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG").setPackage("com.android.systemui").putExtra("package_name", context.getPackageName());
                            Iterator<ResolveInfo> it2 = context.getPackageManager().queryBroadcastReceivers(putExtra2, 0).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ActivityInfo activityInfo2 = it2.next().activityInfo;
                                    if (activityInfo2 != null && (applicationInfo = activityInfo2.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                                        context.sendBroadcast(putExtra2);
                                        break;
                                    }
                                }
                            }
                            m8905R = true;
                            if (!m8905R) {
                            }
                            z8 = true;
                            if (z8) {
                            }
                        } else {
                            if (i8 == 30) {
                                m8905R = AbstractC5427e.m8905R(context);
                                if (!m8905R) {
                                }
                                z8 = true;
                                if (z8) {
                                }
                            }
                            m8905R = false;
                            if (!m8905R) {
                            }
                            z8 = true;
                            if (z8) {
                            }
                        }
                    }
                }
                m10649c = m10649c();
            } else {
                m10649c = m10649c();
            }
        } else {
            m10649c = false;
        }
        return m10649c || performClick;
    }

    @Deprecated
    public void setAlwaysVisible(boolean z8) {
    }

    public void setCheatSheetEnabled(boolean z8) {
        if (z8 != this.f25100A) {
            this.f25100A = z8;
            m10650d();
        }
    }

    public void setDialogFactory(C6271u c6271u) {
        if (c6271u == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        this.f25104p = c6271u;
    }

    public void setRemoteIndicatorDrawable(Drawable drawable) {
        this.f25109u = 0;
        setRemoteIndicatorDrawableInternal(drawable);
    }

    public void setRemoteIndicatorDrawableInternal(Drawable drawable) {
        AsyncTaskC6251a asyncTaskC6251a = this.f25107s;
        if (asyncTaskC6251a != null) {
            asyncTaskC6251a.cancel(false);
        }
        Drawable drawable2 = this.f25108t;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f25108t);
        }
        if (drawable != null) {
            ColorStateList colorStateList = this.f25112x;
            if (colorStateList != null) {
                drawable = AbstractC6437i.m11028R(drawable.mutate());
                drawable.setTintList(colorStateList);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
        }
        this.f25108t = drawable;
        refreshDrawableState();
    }

    public void setRouteSelector(C12104p c12104p) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f25103o.equals(c12104p)) {
            return;
        }
        if (this.f25105q) {
            boolean m19332d = this.f25103o.m19332d();
            C6239F c6239f = this.f25102n;
            C12068C c12068c = this.f25101m;
            if (!m19332d) {
                c12068c.m19253j(c6239f);
            }
            if (!c12104p.m19332d()) {
                c12068c.m19252a(c12104p, c6239f, 0);
            }
        }
        this.f25103o = c12104p;
        m10648b();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        Drawable drawable = this.f25108t;
        if (drawable != null) {
            drawable.setVisible(i8 == 0, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f25108t;
    }
}
