package p071I1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.anilili.MainActivity;
import p063H1.AbstractC1420a;
import p079J1.AbstractC1900d;
import p188W.AbstractC5147m;

/* renamed from: I1.A */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C1663A implements LayoutInflater.Factory2 {

    /* renamed from: m */
    public final AbstractC1675M f5838m;

    public LayoutInflaterFactory2C1663A(AbstractC1675M abstractC1675M) {
        this.f5838m = abstractC1675M;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z8;
        C1682U m3646g;
        boolean equals = C1715z.class.getName().equals(str);
        AbstractC1675M abstractC1675M = this.f5838m;
        if (equals) {
            return new C1715z(context, attributeSet, abstractC1675M);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1420a.f4940a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z8 = AbstractComponentCallbacksC1710u.class.isAssignableFrom(C1668F.m3601b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z8 = false;
                }
                if (z8) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC1710u m3617C = resourceId != -1 ? abstractC1675M.m3617C(resourceId) : null;
                    if (m3617C == null && string != null) {
                        m3617C = abstractC1675M.m3618D(string);
                    }
                    if (m3617C == null && id != -1) {
                        m3617C = abstractC1675M.m3617C(id);
                    }
                    if (m3617C == null) {
                        C1668F m3620G = abstractC1675M.m3620G();
                        context.getClassLoader();
                        m3617C = m3620G.m3603a(attributeValue);
                        m3617C.f6087z = true;
                        m3617C.f6051J = resourceId != 0 ? resourceId : id;
                        m3617C.f6052K = id;
                        m3617C.f6053L = string;
                        m3617C.f6042A = true;
                        m3617C.f6047F = abstractC1675M;
                        C1713x c1713x = abstractC1675M.f5893w;
                        m3617C.f6048G = c1713x;
                        MainActivity mainActivity = c1713x.f6093o;
                        m3617C.f6058Q = true;
                        if ((c1713x != null ? c1713x.f6092n : null) != null) {
                            m3617C.f6058Q = true;
                        }
                        m3646g = abstractC1675M.m3636a(m3617C);
                        if (AbstractC1675M.m3610J(2)) {
                            Log.v("FragmentManager", "Fragment " + m3617C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (m3617C.f6042A) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        m3617C.f6042A = true;
                        m3617C.f6047F = abstractC1675M;
                        C1713x c1713x2 = abstractC1675M.f5893w;
                        m3617C.f6048G = c1713x2;
                        MainActivity mainActivity2 = c1713x2.f6093o;
                        m3617C.f6058Q = true;
                        if ((c1713x2 != null ? c1713x2.f6092n : null) != null) {
                            m3617C.f6058Q = true;
                        }
                        m3646g = abstractC1675M.m3646g(m3617C);
                        if (AbstractC1675M.m3610J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + m3617C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    AbstractC1900d.m3937d(m3617C, viewGroup);
                    m3617C.f6059R = viewGroup;
                    m3646g.m3683k();
                    m3646g.m3681i();
                    throw new IllegalStateException(AbstractC5147m.m8443n("Fragment ", attributeValue, " did not create a view."));
                }
            }
        }
        return null;
    }
}
