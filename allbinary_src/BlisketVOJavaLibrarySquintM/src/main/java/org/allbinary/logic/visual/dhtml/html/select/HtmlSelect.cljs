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
;; package org.allbinary.logic.visual.dhtml.html.select

(ns HtmlSelect (:require-macros [JR]))

(JR/register 'HtmlSelect 'HtmlTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :END nil)
  (JR/fdefault this :STARTSELECT nil)
  (JR/fdefault this :ENDSELECT nil)
  (JR/fdefault this :SIZE nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :STARTOPTION nil)
  (JR/fdefault this :SELETED nil)
  (JR/fdefault this :ENDOPTION nil)
  (JR/fdefault this :before nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :after nil)
  (JR/fdefault this :size nil)
  (JR/fdefault this :selected nil)
  (JR/fdefault this :options nil)
  (JR/fdefault this :multiple nil)
  (JR/fdefault this :isMultipleSelect false)
    (JR/fset this :END ">")
    (JR/fset this :STARTSELECT "<SELECT ")
    (JR/fset this :ENDSELECT "</SELECT>")
    (JR/fset this :SIZE "SIZE=\"")
    (JR/fset this :NAME "NAME=\"")
    (JR/fset this :STARTOPTION "<OPTION")
    (JR/fset this :SELETED "SELECTED")
    (JR/fset this :ENDOPTION "</OPTION>")
    (JR/fset this :multiple "multiple")
    (JR/fset this :isMultipleSelect false)
  this)

    
(defn jinit_4 [this p_before p_size p_name p_after]
  (let [ l_before (volatile! p_before) l_size (volatile! p_size) l_name (volatile! p_name) l_after (volatile! p_after)]
    (HtmlTag/jinit_0 this) (jinitfields this)
        (JR/fset this :before @l_before)
        (JR/fset this :size @l_size)
        (JR/fset this :name @l_name)
        (JR/fset this :after @l_after)
        (JR/fset this :options (BasicArrayListD/jnew_0)))
  this)

(defn jnew_4 [p_before p_size p_name p_after ]
  (let [o (JR/alloc 'HtmlSelect)] (jinit_4 o p_before p_size p_name p_after) o))

    
(defn jm_addOption_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke (JR/fget this :options) :jm_add_1 @l_key)))
(JR/signature 'HtmlSelect :jm_addOption_1 "Ljava/lang/String;" 'jm_addOption_1)

    
(defn jm_addOptions_1 [this p_fileName]
  (let [ l_fileName (volatile! p_fileName) l_lineReader (volatile! nil) l_option (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_lineReader (LineReader/jnew_1 @l_fileName))
            (JR/jwhile false false (JR/invoke @l_lineReader :jm_hasNext_0)
                (vreset! l_option (JR/invoke @l_lineReader :jm_next_0))
                (JR/invoke this :jm_addOption_1 @l_option)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke this :jm_addOption_1 "Error")) :else (throw jt)))))))
(JR/signature 'HtmlSelect :jm_addOptions_1 "Ljava/lang/String;" 'jm_addOptions_1)

    
(defn jm_setSelected_1 [this p_selected]
  (let [ l_selected (volatile! p_selected)]
        (JR/fset this :selected @l_selected)))
(JR/signature 'HtmlSelect :jm_setSelected_1 "Ljava/lang/String;" 'jm_setSelected_1)

    
(defn jm_isMultiple_0 [this]
  (let []
        (JR/fget this :isMultipleSelect)))

    
(defn jm_setMultiple_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :isMultipleSelect @l_value)))
(JR/signature 'HtmlSelect :jm_setMultiple_1 "Z" 'jm_setMultiple_1)

    
(defn jm_getOptions_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_optionsArray (volatile! nil) l_optionsSize (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_optionsArray (JR/invoke (JR/fget this :options) :jm_toArray_0))
        (vreset! l_optionsSize (JR/alen @l_optionsArray))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_optionsSize) (do (JR/vinc l_i 1 :int false))
            (vreset! l_value (JR/aget* @l_optionsArray @l_i))
            (if (and (some? @l_value) (not (== (JR/invoke @l_value :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)))
                (do
                (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :STARTOPTION))))
                (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :END))))
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_value)))
                (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ENDOPTION))))))))
        @l_result))

    
(defn jm_toString_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_attributeKeys (volatile! nil) l_attributeSize (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_attributeKeys (JR/invoke (JR/invoke (JR/fget this :otherAttributes) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_attributeSize (JR/alen @l_attributeKeys))
        (vreset! l_result (JR/fget this :before))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :STARTSELECT))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :NAME))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :name))))
        (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :SIZE))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :size))))
        (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_attributeSize) (do (JR/vinc l_i 1 :int false))
            (vreset! l_key (JR/aget* @l_attributeKeys @l_i))
            (vreset! l_value (JR/invoke (JR/fget this :otherAttributes) :jm_get_1 @l_key))
            (if (and (some? @l_value) (not (== (JR/invoke @l_value :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0)))
                (do
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_key)))
                (vreset! l_result (str (JR/s @l_result) (JR/s "=\"")))
                (vreset! l_result (str (JR/s @l_result) (JR/s @l_value)))
                (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))))))
        (if (JR/invoke this :jm_isMultiple_0)
            (do
            (vreset! l_result (str (JR/s @l_result) (JR/s (str (JR/s (str (JR/s " ") (JR/s (JR/fget this :multiple)))) (JR/s " ")))))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :END))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/invoke this :jm_getOptions_0))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ENDSELECT))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :after))))
        @l_result))



