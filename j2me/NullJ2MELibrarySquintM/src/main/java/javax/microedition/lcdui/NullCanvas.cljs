;; Generated Code Do Not Modify
;; package javax.microedition.lcdui

(ns NullCanvas (:require-macros [JR]))

(JR/register 'NullCanvas 'Canvas '[])

(def jsv_NULL_CANVAS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_CANVAS [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_CANVAS)
(defn jstatic_set_NULL_CANVAS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_CANVAS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_CANVAS (NullCanvas/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    (Canvas/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'NullCanvas)] (jinit_0 o) o))

    
(defn jm_setFullScreenMode_1 [this p_mode]
  (let [ l_mode (volatile! p_mode)]
        nil))
(JR/signature 'NullCanvas :jm_setFullScreenMode_1 "Z" 'jm_setFullScreenMode_1)

    
(defn jm_sizeChanged_2 [this p_w p_h]
  (let [ l_w (volatile! p_w) l_h (volatile! p_h)]
        nil))
(JR/signature 'NullCanvas :jm_sizeChanged_2 "II" 'jm_sizeChanged_2)

    
(defn jm_getCommandStack_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isCommand_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullCanvas :jm_isCommand_1 "Ljavax/microedition/lcdui/Command;" 'jm_isCommand_1)

    
(defn jm_addCommand_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        nil))
(JR/signature 'NullCanvas :jm_addCommand_1 "Ljavax/microedition/lcdui/Command;" 'jm_addCommand_1)

    
(defn jm_removeCommand_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        nil))
(JR/signature 'NullCanvas :jm_removeCommand_1 "Ljavax/microedition/lcdui/Command;" 'jm_removeCommand_1)

    
(defn jm_removeAllCommands_0 [this]
  (let []
        nil))

    
(defn jm_setCommandListener_1 [this p_l]
  (let [ l_l (volatile! p_l)]
        nil))
(JR/signature 'NullCanvas :jm_setCommandListener_1 "Ljavax/microedition/lcdui/CommandListener;" 'jm_setCommandListener_1)

    
(defn jm_getCustomCommandListener_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_isPaused_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_removePauseCommand_0 [this]
  (let []
        nil))

    
(defn jm_pause_0 [this]
  (let []
        nil))

    
(defn jm_unPause_0 [this]
  (let []
        nil))

    
(defn jm_process_0 [this]
  (let []
        nil))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'NullCanvas :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_destroy_0 [this]
  (let []
        nil))

    
(defn jm_setPaused_1 [this p_isPaused]
  (let [ l_isPaused (volatile! p_isPaused)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'NullCanvas :jm_setPaused_1 "Z" 'jm_setPaused_1)

    
(defn jm_pointerDragged_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'NullCanvas :jm_pointerDragged_2 "II" 'jm_pointerDragged_2)

    
(defn jm_pointerPressed_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'NullCanvas :jm_pointerPressed_2 "II" 'jm_pointerPressed_2)

    
(defn jm_pointerReleased_2 [this p_x p_y]
  (let [ l_x (volatile! p_x) l_y (volatile! p_y)]
        nil))
(JR/signature 'NullCanvas :jm_pointerReleased_2 "II" 'jm_pointerReleased_2)



