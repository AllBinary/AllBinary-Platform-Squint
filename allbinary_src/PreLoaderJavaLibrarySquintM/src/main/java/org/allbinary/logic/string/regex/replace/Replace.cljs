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
;; package org.allbinary.logic.string.regex.replace

(ns Replace (:require-macros [JR]))

(JR/register 'Replace nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :j2seUtil nil)
  (JR/fdefault this :REPLACERS_ nil)
  (JR/fdefault this :ALL nil)
  (JR/fdefault this :FOUND_KEY nil)
  (JR/fdefault this :hashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :j2seUtil (JR/scall 'J2SEUtil :jm_getInstance_0))
    (JR/fset this :REPLACERS_ "Replacers: ")
    (JR/fset this :ALL "all")
    (JR/fset this :FOUND_KEY "found key total: ")
  this)

    
(defn jinit_2_oLjava_lang_String_Ljava_lang_String_ [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
    nil (jinitfields this)
        (JR/fset this :hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/afrom "String" 1 [@l_key]) (JR/afrom "String" 1 [@l_value])))
  this)

(declare jinit_2_oLjava_lang_String_Ljava_lang_String_ jinit_2_oALjava_lang_String_ALjava_lang_String_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Ljava/lang/String;Ljava/lang/String;" jinit_2_oLjava_lang_String_Ljava_lang_String_]["[Ljava/lang/String;[Ljava/lang/String;" jinit_2_oALjava_lang_String_ALjava_lang_String_]] (rest jargs) jargs))

(defn jnew_2 [p_key p_value ]
  (let [o (JR/alloc 'Replace)] (jinit_2 o p_key p_value) o))

    
(defn jinit_2_oALjava_lang_String_ALjava_lang_String_ [this p_keys p_values]
  (let [ l_keys (volatile! p_keys) l_values (volatile! p_values)]
    nil (jinitfields this)
        (JR/fset this :hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 @l_keys @l_values))
  this)

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :hashMap @l_hashMap))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'Replace)] (jinit_1 o p_hashMap) o))

    
(defn jm_all_1 [this p_replace]
  (let [ l_replace (volatile! p_replace)]
        (JR/invoke this :jm_upTo_2 @l_replace java.lang.Integer/MIN_VALUE)))
(JR/signature 'Replace :jm_all_1 "Ljava/lang/String;" 'jm_all_1)

    
(defn jm_upTo_2 [this p_replace p_total]
  (let [ l_replace (volatile! p_replace) l_total (volatile! p_total) l_newStringBuffer (volatile! nil) l_totalNumberOfReplaces (volatile! nil) l_keys (volatile! nil) l_values (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_foundTotal (volatile! nil) l_index (volatile! nil) l_nextKey (volatile! nil) l_end (volatile! nil) l_nextSecondKey (volatile! nil) l_begin2 (volatile! nil) l_begin (volatile! nil) l_end2 (volatile! nil) l_index2 (volatile! nil)]
        (vreset! l_newStringBuffer (StringMaker/jnew_0))
        (vreset! l_totalNumberOfReplaces 0)
        (vreset! l_keys nil)
        (vreset! l_values nil)
        (vreset! l_keyArray (JR/invoke (JR/fget this :j2seUtil) :jm_getHashMapAsArray_1 (JR/fget this :hashMap)))
        (vreset! l_size (JR/alen @l_keyArray))
        (do (vreset! l_index2 0)
            (JR/jfor false false (< @l_index2 @l_size) (do (JR/vinc l_index2 1 :int false))
            (vreset! l_keys (JR/aget* @l_keyArray @l_index2))
            (vreset! l_values (JR/invoke (JR/fget this :hashMap) :jm_get_1 @l_keys))
            (vreset! l_foundTotal 0)
            (vreset! l_index 0)
            (vreset! l_nextKey nil)
            (vreset! l_end 0)
            (vreset! l_nextSecondKey nil)
            (vreset! l_begin2 0)
            (JR/jwhile true false (< @l_index (JR/slength @l_replace))
                (vreset! l_begin (JR/invoke @l_replace :jm_indexOf_2 (JR/aget* @l_keys 0) @l_index))
                (if (not (== @l_begin (int (JR/unchecked-negate (JR/c2i 1)))))
                    (do
                    (JR/vinc l_foundTotal 1 :long false)
                    (if (== (rem @l_foundTotal 100) 0)
                        (do
                        (JR/println* (str (JR/s (JR/fget this :FOUND_KEY)) (JR/s @l_foundTotal)))))
                    (vreset! l_nextKey (JR/aget* @l_keys 0))
                    (vreset! l_end (int (JR/unchecked-add @l_begin (JR/slength @l_nextKey))))
                    (JR/invoke @l_newStringBuffer :jm_delete_2 0 (JR/invoke @l_newStringBuffer :jm_length_0))
                    (JR/invoke @l_newStringBuffer :jm_append_1 (JR/invoke @l_replace :jm_substring_2 0 @l_begin))
                    (JR/invoke @l_newStringBuffer :jm_append_1 (JR/aget* @l_values 0))
                    (vreset! l_index (JR/invoke @l_newStringBuffer :jm_length_0))
                    (JR/invoke @l_newStringBuffer :jm_append_1 (JR/invoke @l_replace :jm_substring_2 @l_end (JR/slength @l_replace)))
                    (vreset! l_replace (JR/to-string-of @l_newStringBuffer))
                    (if (> (JR/alen @l_keys) 1)
                        (do
                        (vreset! l_nextSecondKey (JR/aget* @l_keys 1))
                        (vreset! l_begin2 (JR/invoke @l_replace :jm_indexOf_2 @l_nextSecondKey @l_index))
                        (if (not (== @l_begin2 (int (JR/unchecked-negate (JR/c2i 1)))))
                            (do
                            (vreset! l_end2 (int (JR/unchecked-add @l_begin2 (JR/slength @l_nextSecondKey))))
                            (JR/invoke @l_newStringBuffer :jm_delete_2 0 (JR/invoke @l_newStringBuffer :jm_length_0))
                            (JR/invoke @l_newStringBuffer :jm_append_1 (JR/invoke @l_replace :jm_substring_2 0 @l_begin2))
                            (JR/invoke @l_newStringBuffer :jm_append_1 (JR/aget* @l_values 1))
                            (vreset! l_index (JR/invoke @l_newStringBuffer :jm_length_0))
                            (JR/invoke @l_newStringBuffer :jm_append_1 (JR/invoke @l_replace :jm_substring_2 @l_end2 (JR/slength @l_replace)))
                            (vreset! l_replace (JR/to-string-of @l_newStringBuffer))))))
                    (JR/vinc l_totalNumberOfReplaces 1 :int false)
                    (if (and (not (== @l_total java.lang.Integer/MIN_VALUE)) (>= @l_totalNumberOfReplaces @l_total))
                        (do
                        (JR/jbreak))))
                    (do
                    (JR/jbreak))))))
        (if (> @l_totalNumberOfReplaces 0)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :REPLACE))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Total Number Of Replaces: ") (JR/s @l_totalNumberOfReplaces)) this (JR/fget this :ALL))))))
        @l_replace))
(JR/signature 'Replace :jm_upTo_2 "Ljava/lang/String;I" 'jm_upTo_2)

    
(defn jm_line_1 [this p_replace]
  (let [ l_replace (volatile! p_replace) l_newStringBuffer (volatile! nil) l_totalNumberOfReplaces (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_begin (volatile! nil) l_end (volatile! nil) l_index2 (volatile! nil)]
        (vreset! l_newStringBuffer (StringMaker/jnew_0))
        (vreset! l_totalNumberOfReplaces 0)
        (vreset! l_key nil)
        (vreset! l_value nil)
        (vreset! l_keyArray (JR/invoke (JR/fget this :j2seUtil) :jm_getHashMapAsArray_1 (JR/fget this :hashMap)))
        (vreset! l_size (JR/alen @l_keyArray))
        (do (vreset! l_index2 0)
            (JR/jfor false false (< @l_index2 @l_size) (do (JR/vinc l_index2 1 :int false))
            (vreset! l_key (JR/aget* @l_keyArray @l_index2))
            (vreset! l_value (JR/invoke (JR/fget this :hashMap) :jm_get_1 @l_key))
            (vreset! l_index 0)
            (JR/jwhile true false (< @l_index (JR/slength @l_replace))
                (JR/invoke @l_newStringBuffer :jm_delete_2 0 (JR/invoke @l_newStringBuffer :jm_length_0))
                (vreset! l_begin (JR/invoke @l_replace :jm_indexOf_2 @l_key @l_index))
                (if (not (== @l_begin (int (JR/unchecked-negate (JR/c2i 1)))))
                    (do
                    (JR/println* (JR/fget this :FOUND_KEY))
                    (vreset! l_end (int (JR/unchecked-add (JR/invoke @l_replace :jm_indexOf_2 \newline (int (JR/unchecked-add @l_begin (JR/slength @l_key)))) 1)))
                    (if (>= @l_end 0)
                        (do
                        (JR/invoke @l_newStringBuffer :jm_append_1 (JR/invoke @l_replace :jm_substring_2 0 @l_begin))
                        (vreset! l_index (JR/invoke @l_newStringBuffer :jm_length_0))
                        (JR/invoke @l_newStringBuffer :jm_append_1 (JR/invoke @l_replace :jm_substring_2 @l_end (JR/slength @l_replace)))
                        (vreset! l_replace (JR/to-string-of @l_newStringBuffer))
                        (JR/vinc l_totalNumberOfReplaces 1 :int false))))
                    (do
                    (JR/jbreak))))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :REPLACE))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Total Number Of Replaces: ") (JR/s @l_totalNumberOfReplaces)) this (JR/fget this :ALL))))
        @l_replace))
(JR/signature 'Replace :jm_line_1 "Ljava/lang/String;" 'jm_line_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_stringUtil (volatile! nil) l_appUrlGlobals (volatile! nil) l_testString (volatile! nil) l_replace (volatile! nil) l_replaceCat (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (vreset! l_appUrlGlobals (AppUrlGlobals/jnew_0))
            (JR/invoke @l_appUrlGlobals :jm_setWebappPath_1 "G:/mnt/bc/mydev/work/allbinary_src/ToolsJavaLibrary/tools")
            (JR/scall 'URLGLOBALS :jm_init_1 @l_appUrlGlobals)
            (vreset! l_testString "\"super gun\" big tank \"goodgunriflegun")
            (vreset! l_replace (Replace/jnew_2 "gun" "abcdefghijklmnopqrstuxwxyzabcdefghijklmnopqrstuxwxyz"))
            (JR/println* (str (JR/s "Old String: ") (JR/s @l_testString)))
            (vreset! l_testString (JR/invoke @l_replace :jm_all_1 @l_testString))
            (JR/println* (str (JR/s "New String: ") (JR/s @l_testString)))
            (vreset! l_replaceCat (Replace/jnew_2 "abcdefghijklmnopqrstuxwxyzabcdefghijklmnopqrstuxwxyz" (JR/fget @l_stringUtil :EMPTY_STRING)))
            (vreset! l_testString (JR/invoke @l_replaceCat :jm_all_1 @l_testString))
            (JR/println* (str (JR/s "New String: ") (JR/s @l_testString))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))



