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
;; package org.allbinary.graphics.j2me.workarea

(ns WorkAreaDom (:require-macros [JR]))

(JR/register 'WorkAreaDom nil '[])

(def jsv_WORKAREA (atom nil))
(def jsv_NAME (atom nil))
(def jsv_FRAMES (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_WORKAREA [] (JR/ensure-init jclinit-state jclinit) @jsv_WORKAREA)
(defn jstatic_set_WORKAREA [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WORKAREA v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_FRAMES [] (JR/ensure-init jclinit-state jclinit) @jsv_FRAMES)
(defn jstatic_set_FRAMES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FRAMES v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_WORKAREA "workArea")
    (reset! jsv_NAME "name")
    (reset! jsv_FRAMES "frames")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :canvasNodeList nil)
  this)

    
(defn jinit_1 [this p_document]
  (let [ l_document (volatile! p_document) l_workAreaNodeList (volatile! nil) l_numberOfworkAreas (volatile! nil) l_numberOfNodes (volatile! nil) l_nameNode (volatile! nil) l_nameTextNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_workAreaNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (WorkAreaDom/jstatic_WORKAREA)))
        (if (some? @l_workAreaNodeList)
            (do
            (vreset! l_numberOfworkAreas (JR/invoke @l_workAreaNodeList :jm_getLength_0))
            (if (== @l_numberOfworkAreas 1)
                (do
                (vreset! l_numberOfNodes (JR/invoke @l_workAreaNodeList :jm_getLength_0))
                (vreset! l_nameNode (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_searchNodeList_2 (WorkAreaDom/jstatic_NAME) (JR/invoke (JR/invoke @l_workAreaNodeList :jm_item_1 0) :jm_getChildNodes_0)))
                (vreset! l_nameTextNode (JR/invoke @l_nameNode :jm_getFirstChild_0))
                (JR/fset this :name (JR/invoke @l_nameTextNode :jm_getNodeValue_0)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Wrong Number of WorkAreas: ") (JR/s @l_numberOfworkAreas))))))
            (JR/fset this :canvasNodeList (JR/invoke (JR/scall 'DomHelper :jm_getInstance_0) :jm_getChildrenWithoutTextNodes_2 (WorkAreaDom/jstatic_FRAMES) (JR/invoke (JR/invoke @l_workAreaNodeList :jm_item_1 0) :jm_getChildNodes_0))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "workArea Node Not Found")))))
  this)

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'WorkAreaDom)] (jinit_1 o p_document) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getCanvasNodes_0 [this]
  (let []
        (JR/fget this :canvasNodeList)))



