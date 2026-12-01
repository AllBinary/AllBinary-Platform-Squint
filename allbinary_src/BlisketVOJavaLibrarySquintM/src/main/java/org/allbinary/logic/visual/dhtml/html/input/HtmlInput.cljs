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
;; package org.allbinary.logic.visual.dhtml.html.input

(ns HtmlInput (:require-macros [JR]))

(JR/register 'HtmlInput 'HtmlTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :END nil)
  (JR/fdefault this :STARTINPUT nil)
  (JR/fdefault this :ENDINPUT nil)
  (JR/fdefault this :TYPE nil)
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :before nil)
  (JR/fdefault this :type nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :after nil)
    (JR/fset this :END ">")
    (JR/fset this :STARTINPUT "<INPUT ")
    (JR/fset this :ENDINPUT "</INPUT>")
    (JR/fset this :TYPE "TYPE=\"")
    (JR/fset this :NAME "NAME=\"")
  this)

    
(defn jinit_4 [this p_before p_type p_name p_after]
  (let [ l_before (volatile! p_before) l_type (volatile! p_type) l_name (volatile! p_name) l_after (volatile! p_after)]
    (HtmlTag/jinit_0 this) (jinitfields this)
        (JR/fset this :before @l_before)
        (JR/fset this :type @l_type)
        (JR/fset this :name @l_name)
        (JR/fset this :after @l_after))
  this)

(defn jnew_4 [p_before p_type p_name p_after ]
  (let [o (JR/alloc 'HtmlInput)] (jinit_4 o p_before p_type p_name p_after) o))

    
(defn jm_toString_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_attributeKeys (volatile! nil) l_attributeSize (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_attributeKeys (JR/invoke (JR/invoke (JR/fget this :otherAttributes) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_attributeSize (JR/alen @l_attributeKeys))
        (vreset! l_result (JR/fget this :before))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :STARTINPUT))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :TYPE))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :type))))
        (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :NAME))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :name))))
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
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :END))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ENDINPUT))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :after))))
        @l_result))



