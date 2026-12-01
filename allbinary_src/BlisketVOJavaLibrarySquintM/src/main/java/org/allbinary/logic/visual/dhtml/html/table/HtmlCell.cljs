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
;; package org.allbinary.logic.visual.dhtml.html.table

(ns HtmlCell (:require-macros [JR]))

(JR/register 'HtmlCell 'HtmlTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :END nil)
  (JR/fdefault this :START nil)
  (JR/fdefault this :ENDTAG nil)
  (JR/fdefault this :HEIGHT nil)
  (JR/fdefault this :WIDTH nil)
  (JR/fdefault this :height nil)
  (JR/fdefault this :width nil)
  (JR/fdefault this :before nil)
  (JR/fdefault this :body nil)
  (JR/fdefault this :after nil)
    (JR/fset this :END ">")
    (JR/fset this :START "<td ")
    (JR/fset this :ENDTAG "</td>")
    (JR/fset this :HEIGHT "height")
    (JR/fset this :WIDTH "width")
  this)

    
(defn jinit_4 [this p_before p_width p_height p_after]
  (let [ l_before (volatile! p_before) l_width (volatile! p_width) l_height (volatile! p_height) l_after (volatile! p_after)]
    (HtmlTag/jinit_0 this) (jinitfields this)
        (JR/fset this :before (JR/new-string @l_before))
        (JR/fset this :after (JR/new-string @l_after))
        (JR/fset this :height (JR/new-string @l_height))
        (JR/fset this :width (JR/new-string @l_width))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :HEIGHT) (JR/fget this :height))
        (JR/invoke this :jm_addAttribute_2 (JR/fget this :WIDTH) (JR/fget this :width)))
  this)

(defn jnew_4 [p_before p_width p_height p_after ]
  (let [o (JR/alloc 'HtmlCell)] (jinit_4 o p_before p_width p_height p_after) o))

    
(defn jm_addText_1 [this p_body]
  (let [ l_body (volatile! p_body)]
        (JR/fset this :body @l_body)))
(JR/signature 'HtmlCell :jm_addText_1 "Ljava/lang/String;" 'jm_addText_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_attributeKeys (volatile! nil) l_attributeSize (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_attributeKeys (JR/invoke (JR/invoke (JR/fget this :otherAttributes) :jm_keySet_0) :jm_toArray_0))
        (vreset! l_attributeSize (JR/alen @l_attributeKeys))
        (vreset! l_result (JR/fget this :before))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :START))))
        (vreset! l_result (str (JR/s @l_result) (JR/s " ")))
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
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :body))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ENDTAG))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :after))))
        @l_result))



