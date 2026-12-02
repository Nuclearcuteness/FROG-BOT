package p449z7;

import java.util.Comparator;
import p195W6.AbstractC5444k;

/* renamed from: z7.l */
/* loaded from: classes.dex */
public final class C12491l implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        AbstractC5444k.m9028h(str, "a");
        AbstractC5444k.m9028h(str2, "b");
        int min = Math.min(str.length(), str2.length());
        for (int i8 = 4; i8 < min; i8++) {
            char charAt = str.charAt(i8);
            char charAt2 = str2.charAt(i8);
            if (charAt != charAt2) {
                return AbstractC5444k.m9029i(charAt, charAt2) < 0 ? -1 : 1;
            }
        }
        int length = str.length();
        int length2 = str2.length();
        if (length != length2) {
            return length < length2 ? -1 : 1;
        }
        return 0;
    }
}
