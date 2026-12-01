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
;; package org.allbinary.logic.visual.dhtml.html

(ns HtmlForm (:require-macros [JR]))

(JR/register 'HtmlForm nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :FORMBEGIN nil)
  (JR/fdefault this :END nil)
  (JR/fdefault this :FORMEND nil)
  (JR/fdefault this :ACTION nil)
  (JR/fdefault this :GET nil)
  (JR/fdefault this :POST nil)
  (JR/fdefault this :METHODS nil)
  (JR/fdefault this :METHOD nil)
  (JR/fdefault this :method nil)
  (JR/fdefault this :action nil)
  (JR/fdefault this :inputs nil)
    (JR/fset this :FORMBEGIN "<form ")
    (JR/fset this :END ">")
    (JR/fset this :FORMEND "</form>")
    (JR/fset this :ACTION "ACTION=\"")
    (JR/fset this :GET "GET\"")
    (JR/fset this :POST "POST\"")
    (JR/fset this :METHODS (JR/afrom "String" 1 [(JR/fget this :GET) (JR/fget this :POST)]))
    (JR/fset this :METHOD "METHOD=\"")
  this)

    
(defn jinit_1 [this p_action]
  (let [ l_action (volatile! p_action)]
    nil (jinitfields this)
        (JR/fset this :action @l_action)
        (JR/fset this :inputs (BasicArrayListD/jnew_0)))
  this)

(defn jnew_1 [p_action ]
  (let [o (JR/alloc 'HtmlForm)] (jinit_1 o p_action) o))

    
(defn jm_setPost_0 [this]
  (let []
        (JR/fset this :method (JR/fget this :POST))))

    
(defn jm_setGet_0 [this]
  (let []
        (JR/fset this :method (JR/fget this :GET))))

    
(defn jm_addInput_1 [this p_htmlInput]
  (let [ l_htmlInput (volatile! p_htmlInput)]
        (JR/invoke (JR/fget this :inputs) :jm_add_1 @l_htmlInput)))
(JR/signature 'HtmlForm :jm_addInput_1 "Lorg/allbinary/logic/visual/dhtml/html/input/HtmlInput;" 'jm_addInput_1)

    
(defn jm_addTable_1 [this p_htmlTable]
  (let [ l_htmlTable (volatile! p_htmlTable)]
        (JR/invoke (JR/fget this :inputs) :jm_add_1 @l_htmlTable)))
(JR/signature 'HtmlForm :jm_addTable_1 "Lorg/allbinary/logic/visual/dhtml/html/table/HtmlTable;" 'jm_addTable_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringUtil (volatile! nil) l_result (volatile! nil) l_inputArray (volatile! nil) l_inputSize (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_result (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_inputArray (JR/invoke (JR/fget this :inputs) :jm_toArray_0))
        (vreset! l_inputSize (JR/alen @l_inputArray))
        (vreset! l_result (JR/fget this :FORMBEGIN))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :METHOD))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :method))))
        (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :ACTION))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :action))))
        (vreset! l_result (str (JR/s @l_result) (JR/s "\" ")))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :END))))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_inputSize) (do (JR/vinc l_i 1 :int false))
            (vreset! l_result (str (JR/s @l_result) (JR/s (JR/to-string-of (JR/aget* @l_inputArray @l_i)))))
            (vreset! l_result (str (JR/s @l_result) (JR/s " ")))))
        (vreset! l_result (str (JR/s @l_result) (JR/s (JR/fget this :FORMEND))))
        @l_result))



