select * from Users
where REGEXP_lIKE(mail,
                     '^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$','c');