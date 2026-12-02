package p236b2;

import android.util.SparseArray;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p068H7.C1497g;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.AbstractC5617G;

/* renamed from: b2.w */
/* loaded from: classes3.dex */
public final class C6337w extends AbstractC6325k {

    /* renamed from: s */
    public static final Pattern f25591s = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: t */
    public static final Pattern f25592t = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: u */
    public static final Pattern f25593u = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
    
        if (r16.renameTo(r1) == false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6337w m10933b(File file, long j8, long j9, C1497g c1497g) {
        File file2;
        long j10;
        String group;
        File m10936e;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            String name2 = file.getName();
            Matcher matcher = f25592t.matcher(name2);
            if (!matcher.matches()) {
                matcher = f25591s.matcher(name2);
                if (matcher.matches()) {
                    group = matcher.group(1);
                    group.getClass();
                    if (group != null) {
                    }
                    m10936e = null;
                    if (m10936e != null) {
                    }
                    return null;
                }
                group = null;
                if (group != null) {
                }
                m10936e = null;
                if (m10936e != null) {
                }
                return null;
            }
            group = matcher.group(1);
            group.getClass();
            String str = AbstractC5617G.f22445a;
            int length = group.length();
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (group.charAt(i10) == '%') {
                    i9++;
                }
            }
            if (i9 != 0) {
                int i11 = length - (i9 * 2);
                StringBuilder sb = new StringBuilder(i11);
                Matcher matcher2 = AbstractC5617G.f22450f.matcher(group);
                while (i9 > 0 && matcher2.find()) {
                    String group2 = matcher2.group(1);
                    group2.getClass();
                    char parseInt = (char) Integer.parseInt(group2, 16);
                    sb.append((CharSequence) group, i8, matcher2.start());
                    sb.append(parseInt);
                    i8 = matcher2.end();
                    i9--;
                }
                if (i8 < length) {
                    sb.append((CharSequence) group, i8, length);
                }
                if (sb.length() == i11) {
                    group = sb.toString();
                }
                group = null;
            }
            if (group != null) {
                File parentFile = file.getParentFile();
                AbstractC3489c.m6427G(parentFile);
                C6329o m3222h = c1497g.m3222h(group);
                String group3 = matcher.group(2);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String group4 = matcher.group(3);
                group4.getClass();
                m10936e = m10936e(parentFile, m3222h.f25564a, parseLong, Long.parseLong(group4));
            }
            m10936e = null;
            if (m10936e != null) {
                file2 = m10936e;
                name = m10936e.getName();
            }
            return null;
        }
        file2 = file;
        Matcher matcher3 = f25593u.matcher(name);
        if (matcher3.matches()) {
            String group5 = matcher3.group(1);
            group5.getClass();
            String str2 = (String) ((SparseArray) c1497g.f5255c).get(Integer.parseInt(group5));
            if (str2 != null) {
                long length2 = j8 == -1 ? file2.length() : j8;
                if (length2 != 0) {
                    String group6 = matcher3.group(2);
                    group6.getClass();
                    long parseLong2 = Long.parseLong(group6);
                    if (j9 == -9223372036854775807L) {
                        String group7 = matcher3.group(3);
                        group7.getClass();
                        j10 = Long.parseLong(group7);
                    } else {
                        j10 = j9;
                    }
                    return new C6337w(str2, parseLong2, length2, j10, file2);
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static C6337w m10934c(File file, long j8, C1497g c1497g) {
        return m10933b(file, j8, -9223372036854775807L, c1497g);
    }

    /* renamed from: d */
    public static C6337w m10935d(long j8, long j9, String str) {
        return new C6337w(str, j8, j9, -9223372036854775807L, null);
    }

    /* renamed from: e */
    public static File m10936e(File file, int i8, long j8, long j9) {
        StringBuilder sb = new StringBuilder();
        sb.append(i8);
        sb.append(".");
        sb.append(j8);
        sb.append(".");
        return new File(file, AbstractC4069E1.m7230p(j9, ".v3.exo", sb));
    }
}
