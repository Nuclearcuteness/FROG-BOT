package p341n;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.frogmode.skeleton.R;

/* renamed from: n.c */
/* loaded from: classes3.dex */
public final class C10231c extends ContextWrapper {

    /* renamed from: a */
    public int f43624a;

    /* renamed from: b */
    public Resources.Theme f43625b;

    /* renamed from: c */
    public LayoutInflater f43626c;

    /* renamed from: d */
    public Resources f43627d;

    public C10231c(Context context, int i8) {
        super(context);
        this.f43624a = i8;
    }

    /* renamed from: a */
    public final void m16343a() {
        if (this.f43625b == null) {
            this.f43625b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f43625b.setTo(theme);
            }
        }
        this.f43625b.applyStyle(this.f43624a, true);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f43627d == null) {
            this.f43627d = super.getResources();
        }
        return this.f43627d;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f43626c == null) {
            this.f43626c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f43626c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f43625b;
        if (theme != null) {
            return theme;
        }
        if (this.f43624a == 0) {
            this.f43624a = R.style.Theme_AppCompat_Light;
        }
        m16343a();
        return this.f43625b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i8) {
        if (this.f43624a != i8) {
            this.f43624a = i8;
            m16343a();
        }
    }
}
