package ru.bitec.app.demo.lesson10.fireworks

import ru.bitec.app.btk.gl.CustomAvi
import ru.bitec.app.btk.html.web.{Btk_HtmlWebAbsAvi, WebExtResponse}
import ru.bitec.app.gtk.eclipse.exception.AppCodeNotImplemented
import ru.bitec.app.gtk.gl.Recs
import ru.bitec.app.gtk.lang.NString
import ru.bitec.app.gtk.lang.json.JObject
import ru.bitec.gtk.core.AvmFile

object Demo_Lesson10FireworksAvi extends Demo_Lesson10FireworksAvi

@AvmFile(name = "Demo_Lesson10Fireworks.avm.xml")
class Demo_Lesson10FireworksAvi extends CustomAvi with Btk_HtmlWebAbsAvi {

  override def list(): List = {
    new List {
      override def meta = this
    }
  }

  override def card(): Card = {
    new Card {
      override def meta = this
    }
  }

  override def lookup(): Lookup = {
    new Lookup {
      override def meta = this
    }
  }

  def html(): Html = {
    new Html {
      override def meta = this
    }
  }


  trait Default extends super.Default

  trait List extends Default with super.List

  trait Card extends Default with super.Card

  trait Lookup extends Default with super.Lookup

  trait Html extends Default with WebHtml {

    override def onBeforeNavigate(url: NString): WebExtResponse = {
      throw AppCodeNotImplemented()
    }


    def onSubmitForm(data: JObject): WebExtResponse = {
      throw AppCodeNotImplemented()
    }

    override def getHtmlText: NString = {
      s"""
        <html>
          <head>
          </head>
          <body width="100%" height="100%" style="background:#000;">
            <canvas width="1024" height="768" id="fireworks-canvas" style="background:#000; display:block; position: absolute; bottom: 10px; left: 200px;"></canvas>
            <script src="${relativeResourceRoot}demo/fireworks/js/fireworks.js"></script>
            <script>
            window.onload = function () {
                var firework = JS_FIREWORKS.Fireworks({
                    id : 'fireworks-canvas',
                    hue : 120,
                    particleCount : 50,
                    delay : 0,
                    minDelay : 20,
                    maxDelay : 40,
                    boundaries : { // of respawn and target
                        top: 50,
                        bottom: 240,
                        left: 50,
                        right: 900
                    },
                    fireworkSpeed : 2,
                    fireworkAcceleration : 1.05,
                    particleFriction : .95,
                    particleGravity : 1.5
                });
                firework.start();
            };
            </script>
          </body>
         </html>
         """
    }

    case class Row(var cData: NString)
    override def onRefresh: Recs = {
      Row(getHtmlText)
    }
  }


}