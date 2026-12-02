package p303j;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p188W.AbstractC5147m;

/* renamed from: j.x */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC8880x implements View.OnClickListener {

    /* renamed from: m */
    public final View f37161m;

    /* renamed from: n */
    public final String f37162n;

    /* renamed from: o */
    public Method f37163o;

    /* renamed from: p */
    public Context f37164p;

    public ViewOnClickListenerC8880x(View view, String str) {
        this.f37161m = view;
        this.f37162n = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f37163o == null) {
            View view2 = this.f37161m;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f37162n;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder m8452w = AbstractC5147m.m8452w("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    m8452w.append(view2.getClass());
                    m8452w.append(str);
                    throw new IllegalStateException(m8452w.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f37163o = method;
                        this.f37164p = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f37163o.invoke(this.f37164p, view);
        } catch (IllegalAccessException e3) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e3);
        } catch (InvocationTargetException e8) {
            throw new IllegalStateException("Could not execute method for android:onClick", e8);
        }
    }
}
