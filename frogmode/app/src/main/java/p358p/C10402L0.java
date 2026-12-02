package p358p;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import p332m.AbstractC10095a;

/* renamed from: p.L0 */
/* loaded from: classes3.dex */
public final class C10402L0 {

    /* renamed from: a */
    public final /* synthetic */ int f44342a;

    public /* synthetic */ C10402L0(int i8) {
        this.f44342a = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x000e, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x000f, code lost:
    
        android.util.Log.e("VdcInflateDelegate", "Exception while inflating <vector>", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0034, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0035, code lost:
    
        android.util.Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0021, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0022, code lost:
    
        android.util.Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", r4);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable m16675a(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        switch (this.f44342a) {
            case 0:
                String classAttribute = attributeSet.getClassAttribute();
                if (classAttribute != null) {
                    try {
                        Drawable drawable = (Drawable) C10402L0.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                        AbstractC10095a.m16030c(drawable, context.getResources(), xmlResourceParser, attributeSet, theme);
                        break;
                    } catch (Exception e3) {
                        Log.e("DrawableDelegate", "Exception while inflating <drawable>", e3);
                        return null;
                    }
                }
                break;
        }
        return null;
    }
}
