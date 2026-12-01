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
;; package org.allbinary.logic.string.tokens

(ns UniqueTokens (:require-macros [JR]))

(JR/register 'UniqueTokens nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :specialCharacters nil)
    (JR/fset this :specialCharacters (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "!")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "@")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :POUND))
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "$")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "%")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "^")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :AMPERSAND))
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :STAR))
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "(")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 ")")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "-")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "_")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "+")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "=")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "\\")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "|")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 ",")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "<")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 ">")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "?")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "/")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "~")
        (JR/invoke (JR/fget this :specialCharacters) :jm_add_1 "`"))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UniqueTokens)] (jinit_0 o) o))

    
(defn jm_getWhithoutDashesAndSkipNumberOnlyTokens_1 [this p_stringVector]
  (let [ l_stringVector (volatile! p_stringVector) l_hashSet (volatile! nil) l_index (volatile! nil) l_commonSeps (volatile! nil) l_keywords (volatile! nil) l_tokenizer (volatile! nil) l_keywordVector (volatile! nil) l_cleanString (volatile! nil) l_spaceTokenizer (volatile! nil) l_subKeywordVector (volatile! nil) l_subCleanString (volatile! nil) l_spaceIndex (volatile! nil) l_forIndex (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_hashSet (JR/jvm-new java.util.HashSet))
            (vreset! l_index 0)
            (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
            (JR/jwhile false false (< @l_index (JR/invoke @l_stringVector :jm_size_0))
                (vreset! l_keywords (JR/invoke @l_stringVector :jm_get_1 @l_index))
                (vreset! l_tokenizer (Tokenizer/jnew_1 (JR/fget @l_commonSeps :COMMA)))
                (vreset! l_keywordVector (JR/invoke @l_tokenizer :jm_getTokensFromString_2 @l_keywords (BasicArrayListD/jnew_0)))
                (do (vreset! l_forIndex 0)
                    (JR/jfor false false (< @l_forIndex (JR/invoke @l_keywordVector :jm_size_0)) (do (JR/vinc l_forIndex 1 :int false))
                    (vreset! l_cleanString (JR/invoke @l_keywordVector :jm_get_1 @l_forIndex))
                    (vreset! l_cleanString (JR/invoke @l_cleanString :jm_trim_0))
                    (if (not (== (JR/invoke @l_cleanString :jm_indexOf_1 \-) (int (JR/unchecked-negate (JR/c2i 1)))))
                        (do
                        (vreset! l_cleanString (JR/invoke (Replace/jnew_2 "-" (JR/fget @l_commonSeps :SPACE)) :jm_all_1 @l_cleanString))))
                    (JR/invoke @l_hashSet :jm_add_1 @l_cleanString)
                    (if (not (== (JR/invoke @l_cleanString :jm_indexOf_1 \space) (int (JR/unchecked-negate (JR/c2i 1)))))
                        (do
                        (vreset! l_spaceTokenizer (Tokenizer/jnew_1 (JR/fget @l_commonSeps :SPACE)))
                        (vreset! l_subKeywordVector (JR/invoke @l_spaceTokenizer :jm_getTokensFromString_2 @l_cleanString (BasicArrayListD/jnew_0)))
                        (do (vreset! l_spaceIndex 0)
                            (JR/jfor false false (< @l_spaceIndex (JR/invoke @l_subKeywordVector :jm_size_0)) (do (JR/vinc l_spaceIndex 1 :int false))
                            (vreset! l_subCleanString (JR/invoke @l_subKeywordVector :jm_get_1 @l_spaceIndex))
                            (if (and (not (JR/invoke this :jm_isSpecialCharacter_1 @l_subCleanString)) (not (JR/invoke this :jm_numberOnly_1 @l_subCleanString)))
                                (do
                                (JR/invoke @l_hashSet :jm_add_1 @l_subCleanString)))))))))
                (JR/vinc l_index 1 :int false))
            (JR/jreturn @l_hashSet))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'UniqueTokens :jm_getWhithoutDashesAndSkipNumberOnlyTokens_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getWhithoutDashesAndSkipNumberOnlyTokens_1)

    
(defn jm_numberOnly_1 [this p_subCleaningString]
  (let [ l_subCleaningString (volatile! p_subCleaningString) l_e (volatile! nil)](JR/method
        (try (do
            (java.lang.Integer/parseInt @l_subCleaningString)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.NumberFormatException) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'UniqueTokens :jm_numberOnly_1 "Ljava/lang/String;" 'jm_numberOnly_1)

    
(defn jm_isSpecialCharacter_1 [this p_subCleaningString]
  (let [ l_subCleaningString (volatile! p_subCleaningString) l_index (volatile! nil)](JR/method
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke (JR/fget this :specialCharacters) :jm_size_0)) (do (JR/vinc l_index 1 :int false))
            (if (== (JR/invoke @l_subCleaningString :jm_compareTo_1 (JR/invoke (JR/fget this :specialCharacters) :jm_get_1 @l_index)) 0)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'UniqueTokens :jm_isSpecialCharacter_1 "Ljava/lang/String;" 'jm_isSpecialCharacter_1)



