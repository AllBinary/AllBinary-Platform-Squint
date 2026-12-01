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
;; package org.allbinary.business.user.commerce.money.payment.gateway.transaction

(ns TransactionResult (:require-macros [JR]))

(JR/register 'TransactionResult nil '[TransactionResultInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :keyValuePairs nil)
  (JR/fdefault this :result nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_result]
  (let [ l_result (volatile! p_result) l_tokenizer (volatile! nil) l_tokens (volatile! nil) l_tokenizer2 (volatile! nil) l_hashtable (volatile! nil) l_exceptionMessage (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (JR/fset this :result @l_result)
            (vreset! l_tokenizer (Tokenizer/jnew_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :AMPERSAND)))
            (vreset! l_tokens (JR/invoke @l_tokenizer :jm_getTokensFromString_2 @l_result (BasicArrayListD/jnew_0)))
            (vreset! l_tokenizer2 (Tokenizer/jnew_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :EQUALS)))
            (vreset! l_hashtable (JR/invoke @l_tokenizer2 :jm_getTokens_1 @l_tokens))
            (JR/invoke (JR/fget this :keyValuePairs) :jm_putAll_1 @l_hashtable))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_exceptionMessage "TransactionResult Constructor Failed")
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_exceptionMessage this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))) :else (throw jt))))))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_result ]
  (let [o (JR/alloc 'TransactionResult)] (jinit_1 o p_result) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_keyValuePairs]
  (let [ l_keyValuePairs (volatile! p_keyValuePairs)]
    nil (jinitfields this)
        (vreset! l_keyValuePairs @l_keyValuePairs)
        (JR/fset this :result "Needs to have the hashmap converted to string for other constructor"))
  this)

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :result)))

    
(defn jm_toHashMap_0 [this]
  (let []
        (JR/fget this :keyValuePairs)))

    
(defn jm_getAllPossibleKeys_0 [this]
  (let [ l_paymentTransactionKeysFactory (volatile! nil) l_verisignResponseKeys (volatile! nil)]
        (vreset! l_paymentTransactionKeysFactory (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0))
        (vreset! l_verisignResponseKeys (BasicArrayListD/jnew_0))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :RESULT)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :PNREF)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :RESPMSG)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AUTHCODE)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AVSADDR)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :AVSZIP)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ORIGRESULT)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :STATUS)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :FRAUDCODE)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :FRAUDMSG)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :ERRCODE)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :SCORE)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :REASON1)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :REASON2)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :REASON3)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION1)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION2)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION3)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION4)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION5)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION6)))
        (JR/invoke @l_verisignResponseKeys :jm_add_1 (JR/to-string-of (JR/fget @l_paymentTransactionKeysFactory :EXCEPTION7)))
        @l_verisignResponseKeys))

    
(defn jm_getValues_0 [this]
  (let [ l_keyVector (volatile! nil) l_valueVector (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_stringUtil (volatile! nil) l_i (volatile! nil)]
        (vreset! l_keyVector (JR/invoke this :jm_getAllPossibleKeys_0))
        (vreset! l_valueVector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_keyVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_key (JR/invoke @l_keyVector :jm_get_1 @l_i))
            (if (JR/invoke (JR/fget this :keyValuePairs) :jm_containsKey_1 @l_key)
                (do
                (JR/invoke @l_valueVector :jm_add_1 (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 @l_key)))
                (do
                (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
                (JR/invoke @l_valueVector :jm_add_1 (JR/fget @l_stringUtil :EMPTY_STRING))))))
        @l_valueVector))

    
(defn jm_getPnRef_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :PNREF)))))

    
(defn jm_getRespMsg_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :RESPMSG)))))

    
(defn jm_getResult_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :RESULT)))))

    
(defn jm_getScore_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :SCORE)))))

    
(defn jm_getStatus_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :STATUS)))))

    
(defn jm_getFraudCode_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :FRAUDCODE)))))

    
(defn jm_getFraudMsg_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :FRAUDMSG)))))

    
(defn jm_getOrigResult_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :ORIGRESULT)))))

    
(defn jm_getAvsAddr_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :AVSADDR)))))

    
(defn jm_getAvsZip_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :AVSZIP)))))

    
(defn jm_getErrCode_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :ERRCODE)))))

    
(defn jm_getException1_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION1)))))

    
(defn jm_getException2_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION2)))))

    
(defn jm_getException3_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION3)))))

    
(defn jm_getException4_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION4)))))

    
(defn jm_getException5_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION5)))))

    
(defn jm_getException6_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION6)))))

    
(defn jm_getException7_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :EXCEPTION7)))))

    
(defn jm_getReason1_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :REASON1)))))

    
(defn jm_getReason2_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :REASON2)))))

    
(defn jm_getReason3_0 [this]
  (let []
        (JR/invoke (JR/fget this :keyValuePairs) :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'PaymentTransactionKeysFactory :jm_getInstance_0) :REASON3)))))



