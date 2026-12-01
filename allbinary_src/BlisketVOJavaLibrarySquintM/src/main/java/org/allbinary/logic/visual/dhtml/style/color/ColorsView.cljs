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
;; package org.allbinary.logic.visual.dhtml.style.color

(ns ColorsView (:require-macros [JR]))

(JR/register 'ColorsView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonPhoneStrings nil)
  (JR/fdefault this :HEXRADIX 0)
  (JR/fdefault this :MAX 0)
  (JR/fdefault this :delta 0)
    (JR/fset this :commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
    (JR/fset this :HEXRADIX 16)
    (JR/fset this :MAX 255)
    (JR/fset this :delta 20)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ColorsView)] (jinit_0 o) o))

    
(defn jm_getColorNode_4 [this p_document p_redIndex p_greenIndex p_blueIndex]
  (let [ l_document (volatile! p_document) l_redIndex (volatile! p_redIndex) l_greenIndex (volatile! p_greenIndex) l_blueIndex (volatile! p_blueIndex) l_hexColorStringBuffer (volatile! nil) l_colorNode (volatile! nil)]
        (vreset! l_hexColorStringBuffer (StringMaker/jnew_0))
        (if (< @l_redIndex (JR/fget this :HEXRADIX))
            (do
            (JR/invoke @l_hexColorStringBuffer :jm_append_1 (JR/fget (JR/fget this :commonPhoneStrings) :ZERO))))
        (JR/invoke @l_hexColorStringBuffer :jm_append_1 (java.lang.Integer/toString @l_redIndex (JR/fget this :HEXRADIX)))
        (if (< @l_greenIndex (JR/fget this :HEXRADIX))
            (do
            (JR/invoke @l_hexColorStringBuffer :jm_append_1 (JR/fget (JR/fget this :commonPhoneStrings) :ZERO))))
        (JR/invoke @l_hexColorStringBuffer :jm_append_1 (java.lang.Integer/toString @l_greenIndex (JR/fget this :HEXRADIX)))
        (if (< @l_blueIndex (JR/fget this :HEXRADIX))
            (do
            (JR/invoke @l_hexColorStringBuffer :jm_append_1 (JR/fget (JR/fget this :commonPhoneStrings) :ZERO))))
        (JR/invoke @l_hexColorStringBuffer :jm_append_1 (java.lang.Integer/toString @l_blueIndex (JR/fget this :HEXRADIX)))
        (vreset! l_colorNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ColorData :jm_getInstance_0) :NAME) (JR/to-string-of @l_hexColorStringBuffer)))
        @l_colorNode))
(JR/signature 'ColorsView :jm_getColorNode_4 "Lorg/w3c/dom/Document;III" 'jm_getColorNode_4)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_blackNode (volatile! nil) l_hexColorStringBuffer (volatile! nil) l_colorNode (volatile! nil) l_index (volatile! nil) l_whiteNode (volatile! nil) l_redIndex (volatile! nil) l_greenIndex (volatile! nil) l_blueIndex (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ColorsData :jm_getInstance_0) :NAME) "RGB Colors In Hex"))
        (vreset! l_blackNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ColorData :jm_getInstance_0) :NAME) "000000"))
        (JR/invoke @l_node :jm_appendChild_1 @l_blackNode)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :MAX)) (do (vreset! l_index (int (JR/unchecked-add @l_index (JR/fget this :delta)))))
            (vreset! l_hexColorStringBuffer (StringMaker/jnew_0))
            (if (< @l_index (JR/fget this :HEXRADIX))
                (do
                (JR/invoke @l_hexColorStringBuffer :jm_append_1 (JR/fget (JR/fget this :commonPhoneStrings) :ZERO))))
            (JR/invoke @l_hexColorStringBuffer :jm_append_1 (java.lang.Integer/toString @l_index (JR/fget this :HEXRADIX)))
            (if (< @l_index (JR/fget this :HEXRADIX))
                (do
                (JR/invoke @l_hexColorStringBuffer :jm_append_1 (JR/fget (JR/fget this :commonPhoneStrings) :ZERO))))
            (JR/invoke @l_hexColorStringBuffer :jm_append_1 (java.lang.Integer/toString @l_index (JR/fget this :HEXRADIX)))
            (if (< @l_index (JR/fget this :HEXRADIX))
                (do
                (JR/invoke @l_hexColorStringBuffer :jm_append_1 (JR/fget (JR/fget this :commonPhoneStrings) :ZERO))))
            (JR/invoke @l_hexColorStringBuffer :jm_append_1 (java.lang.Integer/toString @l_index (JR/fget this :HEXRADIX)))
            (vreset! l_colorNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ColorData :jm_getInstance_0) :NAME) (JR/to-string-of @l_hexColorStringBuffer)))
            (JR/invoke @l_node :jm_appendChild_1 @l_colorNode)))
        (vreset! l_whiteNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'ColorData :jm_getInstance_0) :NAME) "FFFFFF"))
        (JR/invoke @l_node :jm_appendChild_1 @l_whiteNode)
        (do (vreset! l_blueIndex (JR/idiv (JR/fget this :MAX) 2))
            (JR/jfor false false (< @l_blueIndex (JR/fget this :MAX)) (do (vreset! l_blueIndex (int (JR/unchecked-add @l_blueIndex (JR/fget this :delta)))))
            (do (vreset! l_greenIndex 0)
                (JR/jfor false false (< @l_greenIndex (JR/idiv (JR/fget this :MAX) 2)) (do (vreset! l_greenIndex (int (JR/unchecked-add @l_greenIndex (JR/fget this :delta)))))
                (do (vreset! l_redIndex 0)
                    (JR/jfor false false (< @l_redIndex (JR/idiv (JR/fget this :MAX) 2)) (do (vreset! l_redIndex (int (JR/unchecked-add @l_redIndex (JR/fget this :delta)))))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke this :jm_getColorNode_4 @l_document @l_redIndex @l_greenIndex @l_blueIndex))))))))
        (do (vreset! l_redIndex (JR/idiv (JR/fget this :MAX) 2))
            (JR/jfor false false (< @l_redIndex (JR/fget this :MAX)) (do (vreset! l_redIndex (int (JR/unchecked-add @l_redIndex (JR/fget this :delta)))))
            (do (vreset! l_greenIndex 0)
                (JR/jfor false false (< @l_greenIndex (JR/idiv (JR/fget this :MAX) 2)) (do (vreset! l_greenIndex (int (JR/unchecked-add @l_greenIndex (JR/fget this :delta)))))
                (do (vreset! l_blueIndex 0)
                    (JR/jfor false false (< @l_blueIndex (JR/idiv (JR/fget this :MAX) 2)) (do (vreset! l_blueIndex (int (JR/unchecked-add @l_blueIndex (JR/fget this :delta)))))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke this :jm_getColorNode_4 @l_document @l_redIndex @l_greenIndex @l_blueIndex))))))))
        (do (vreset! l_greenIndex (JR/idiv (JR/fget this :MAX) 2))
            (JR/jfor false false (< @l_greenIndex (JR/fget this :MAX)) (do (vreset! l_greenIndex (int (JR/unchecked-add @l_greenIndex (JR/fget this :delta)))))
            (do (vreset! l_redIndex 0)
                (JR/jfor false false (< @l_redIndex (JR/idiv (JR/fget this :MAX) 2)) (do (vreset! l_redIndex (int (JR/unchecked-add @l_redIndex (JR/fget this :delta)))))
                (do (vreset! l_blueIndex 0)
                    (JR/jfor false false (< @l_blueIndex (JR/idiv (JR/fget this :MAX) 2)) (do (vreset! l_blueIndex (int (JR/unchecked-add @l_blueIndex (JR/fget this :delta)))))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke this :jm_getColorNode_4 @l_document @l_redIndex @l_greenIndex @l_blueIndex))))))))
        (do (vreset! l_greenIndex 0)
            (JR/jfor false false (< @l_greenIndex (JR/fget this :MAX)) (do (vreset! l_greenIndex (int (JR/unchecked-add @l_greenIndex (JR/imul 2 (JR/fget this :delta))))))
            (do (vreset! l_redIndex 0)
                (JR/jfor false false (< @l_redIndex (JR/fget this :MAX)) (do (vreset! l_redIndex (int (JR/unchecked-add @l_redIndex (JR/imul 2 (JR/fget this :delta))))))
                (do (vreset! l_blueIndex 0)
                    (JR/jfor false false (< @l_blueIndex (JR/fget this :MAX)) (do (vreset! l_blueIndex (int (JR/unchecked-add @l_blueIndex (JR/imul 2 (JR/fget this :delta))))))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke this :jm_getColorNode_4 @l_document @l_redIndex @l_greenIndex @l_blueIndex))))))))
        @l_node))
(JR/signature 'ColorsView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



