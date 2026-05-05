package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class bn {

    private interface a {
        byte a(int i);

        int a();
    }

    static String a(a aVar) {
        StringBuilder sb = new StringBuilder(aVar.a());
        for (int i = 0; i < aVar.a(); i++) {
            byte bA = aVar.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA >= 32 && bA <= 126) {
                            sb.append((char) bA);
                        } else {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    static String a(final h hVar) {
        return a(new a() { // from class: com.google.b.bn.1
            @Override // com.google.b.bn.a
            public int a() {
                return hVar.b();
            }

            @Override // com.google.b.bn.a
            public byte a(int i) {
                return hVar.a(i);
            }
        });
    }

    static String a(String str) {
        return a(h.a(str));
    }
}
