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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns ToolFactory (:require-macros [JR]))

(JR/register 'ToolFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ToolFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :selectedTool nil)
  (JR/fdefault this :tool nil)
  (JR/fdefault this :SELECTED_LABEL nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :selectedTool nil)
    (JR/fset this :tool nil)
    (JR/fset this :SELECTED_LABEL "Selected: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ToolFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ToolFactory/jstatic_instance)))

    
(defn jm_setSelectedTool_1 [this p_tool]
  (let [ l_tool (volatile! p_tool) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 (str (JR/s (JR/fget this :SELECTED_LABEL)) (JR/s @l_tool)))
            (JR/fset this :tool @l_tool))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setSelectionTool" @l_e)) :else (throw jt)))))))
(JR/signature 'ToolFactory :jm_setSelectedTool_1 "Ljava/lang/String;" 'jm_setSelectedTool_1)

    
(defn jm_getSelectedToolFactory_0 [this]
  (let []
        (JR/invoke (JR/scall 'StatusFactory :jm_getInstance_0) :jm_setStatus_1 (str (JR/s "Tool In Use: ") (JR/s (JR/fget this :tool))))
        (if (some? (JR/fget this :tool))
            (do
            (JR/fset this :selectedTool (JR/invoke (JR/scall 'GraphicItemFactory :jm_getInstance_0) :jm_getInstance_1 (JR/fget this :tool)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "New Tool: ") (JR/s (JR/fget this :selectedTool))) this "getSelectedToolFactory")
            (JR/fget this :selectedTool))
            (do
            nil))))



