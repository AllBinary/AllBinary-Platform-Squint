;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.user.password

(ns Password (:require-macros [JR]))

(JR/register 'Password nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :password nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_password]
  (let [ l_password (volatile! p_password)]
    nil (jinitfields this)
        (JR/fset this :password @l_password))
  this)

(defn jnew_1 [p_password ]
  (let [o (JR/alloc 'Password)] (jinit_1 o p_password) o))

    
(defn jm_set_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :password @l_value)))
(JR/signature 'Password :jm_set_1 "Ljava/lang/String;" 'jm_set_1)

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :password)))

    
(defn jm_isValid_0 [this]
  (let [ l_commonStrings (volatile! nil) l_valid (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (try (do
            (vreset! l_valid true)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VALIDATION))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Password: ") (JR/s (JR/fget this :password))) this (JR/fget @l_commonStrings :IS_VALID))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/fget this :password) 6 (JR/sget 'UserData "MAXLEN")))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VALIDATION))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Password is invalid" this (JR/fget @l_commonStrings :IS_VALID))))
                (vreset! l_valid false)))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VALIDATIONERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" "Password" (JR/fget @l_commonStrings :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_getValidationInfo_0 [this]
  (let [ l_stringUtil (volatile! nil)](JR/method
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/fget this :password) 6 (JR/sget 'UserData "MAXLEN")))
            (do
            (JR/jreturn "Please enter a Password with more than 6 characters.<br />")))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fget @l_stringUtil :EMPTY_STRING))))

    
(defn jm_toVector_1 [this p_secret]
  (let [ l_secret (volatile! p_secret) l_random (volatile! nil) l_vector (volatile! nil)]
        (JR/fset this :password (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 (JR/fget this :password)))
        (vreset! l_random (JR/invoke (JR/jvm-new java.util.Random) :jm_nextInt_1 (JR/sget 'SuperCrypt "KEYMAX")))
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 (JR/to-string-of (long @l_random)))
        (JR/invoke @l_vector :jm_add_1 @l_secret)
        (JR/invoke @l_vector :jm_add_1 (JR/invoke (SuperCrypt/jnew_1 @l_random) :jm_encrypt_1 (JR/fget this :password)))
        @l_vector))
(JR/signature 'Password :jm_toVector_1 "Ljava/lang/String;" 'jm_toVector_1)

    
(defn jm_toHashMap_1 [this p_secret]
  (let [ l_secret (volatile! p_secret) l_values (volatile! nil) l_random (volatile! nil)]
        (JR/fset this :password (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 (JR/fget this :password)))
        (vreset! l_values (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_random (JR/invoke (JR/jvm-new java.util.Random) :jm_nextInt_1 (JR/sget 'SuperCrypt "KEYMAX")))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENCRYPTION) (JR/to-string-of (long @l_random)))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "SECRET") @l_secret)
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "PASSWORD") (JR/invoke (SuperCrypt/jnew_1 @l_random) :jm_encrypt_1 (JR/fget this :password)))
        @l_values))
(JR/signature 'Password :jm_toHashMap_1 "Ljava/lang/String;" 'jm_toHashMap_1)



