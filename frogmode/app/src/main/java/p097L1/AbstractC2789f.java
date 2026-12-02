package p097L1;

import androidx.lifecycle.InterfaceC6230w;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p041E6.C0913l;
import p041E6.InterfaceC0904c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5148m0;
import p188W.C5115V0;
import p195W6.AbstractC5444k;

/* renamed from: L1.f */
/* loaded from: classes.dex */
public abstract class AbstractC2789f {

    /* renamed from: a */
    public static final AbstractC5148m0 f9844a;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002b, code lost:
    
        r1 = r1.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if ((r1 instanceof p188W.AbstractC5148m0) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        r1 = (p188W.AbstractC5148m0) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        r1 = null;
     */
    static {
        Object m7903z;
        try {
            ClassLoader classLoader = InterfaceC6230w.class.getClassLoader();
            AbstractC5444k.m9025e(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                } else if (annotations[i8] instanceof InterfaceC0904c) {
                    break;
                } else {
                    i8++;
                }
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        AbstractC5148m0 abstractC5148m0 = (AbstractC5148m0) (m7903z instanceof C0913l ? null : m7903z);
        if (abstractC5148m0 == null) {
            abstractC5148m0 = new C5115V0(C2788e.f9843n);
        }
        f9844a = abstractC5148m0;
    }
}
