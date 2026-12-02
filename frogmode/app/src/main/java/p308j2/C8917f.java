package p308j2;

import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037E2.InterfaceC0736r;
import p172U1.C4670V;
import p225a2.C5887k;
import p304j$.util.DesugarTimeZone;

/* renamed from: j2.f */
/* loaded from: classes3.dex */
public final class C8917f implements InterfaceC0736r {

    /* renamed from: m */
    public static final Pattern f37309m = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

    @Override // p037E2.InterfaceC0736r
    /* renamed from: X */
    public final Object mo1600X(Uri uri, C5887k c5887k) {
        String readLine = new BufferedReader(new InputStreamReader(c5887k, StandardCharsets.UTF_8)).readLine();
        try {
            Matcher matcher = f37309m.matcher(readLine);
            if (!matcher.matches()) {
                throw C4670V.m7744b("Couldn't parse timestamp: " + readLine, null);
            }
            String group = matcher.group(1);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            long time = simpleDateFormat.parse(group).getTime();
            if (!"Z".equals(matcher.group(2))) {
                long j8 = "+".equals(matcher.group(4)) ? 1L : -1L;
                long parseLong = Long.parseLong(matcher.group(5));
                String group2 = matcher.group(7);
                time -= (((parseLong * 60) + (TextUtils.isEmpty(group2) ? 0L : Long.parseLong(group2))) * 60000) * j8;
            }
            return Long.valueOf(time);
        } catch (ParseException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }
}
