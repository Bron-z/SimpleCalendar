import markdown
import weasyprint
from pathlib import Path

def convert_markdown_to_pdf(md_file, pdf_file):
    """Convert Markdown file to PDF"""
    try:
        # Read the markdown file
        with open(md_file, 'r', encoding='utf-8') as f:
            md_content = f.read()
        
        # Convert markdown to HTML
        html_content = markdown.markdown(md_content, extensions=['tables', 'fenced_code'])
        
        # Create full HTML document
        full_html = f"""
        <!DOCTYPE html>
        <html>
        <head>
            <meta charset="utf-8">
            <title>Fynance App Development Summary</title>
            <style>
                body {{
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    line-height: 1.6;
                    margin: 40px;
                    color: #333;
                }}
                h1 {{
                    color: #9B7EDE;
                    border-bottom: 3px solid #9B7EDE;
                    padding-bottom: 10px;
                }}
                h2 {{
                    color: #6B46C1;
                    margin-top: 30px;
                    border-left: 4px solid #9B7EDE;
                    padding-left: 15px;
                }}
                h3 {{
                    color: #553C9A;
                    margin-top: 25px;
                }}
                .checkmark {{
                    color: #10B981;
                    font-weight: bold;
                }}
                .phase {{
                    background-color: #F3F4F6;
                    padding: 15px;
                    border-radius: 8px;
                    margin: 15px 0;
                    border-left: 4px solid #9B7EDE;
                }}
                .tech-stack {{
                    background-color: #E0E7FF;
                    padding: 10px;
                    border-radius: 6px;
                    margin: 10px 0;
                }}
                .conclusion {{
                    background-color: #FEF3C7;
                    padding: 20px;
                    border-radius: 10px;
                    margin: 20px 0;
                    border: 2px solid #F59E0B;
                }}
                table {{
                    border-collapse: collapse;
                    width: 100%;
                    margin: 15px 0;
                }}
                th, td {{
                    border: 1px solid #D1D5DB;
                    padding: 8px 12px;
                    text-align: left;
                }}
                th {{
                    background-color: #9B7EDE;
                    color: white;
                }}
                code {{
                    background-color: #F3F4F6;
                    padding: 2px 6px;
                    border-radius: 4px;
                    font-family: 'Courier New', monospace;
                }}
                pre {{
                    background-color: #1F2937;
                    color: #F9FAFB;
                    padding: 15px;
                    border-radius: 6px;
                    overflow-x: auto;
                }}
            </style>
        </head>
        <body>
            {html_content}
        </body>
        </html>
        """
        
        # Convert HTML to PDF
        weasyprint.HTML(string=full_html).write_pdf(pdf_file)
        print(f"✅ Successfully converted {md_file} to {pdf_file}")
        
    except ImportError as e:
        print(f"❌ Missing required library: {e}")
        print("Please install required libraries:")
        print("pip install markdown weasyprint")
    except Exception as e:
        print(f"❌ Error converting file: {e}")

if __name__ == "__main__":
    md_file = "Fynance_App_Development_Summary.md"
    pdf_file = "Fynance_App_Development_Summary.pdf"
    
    if Path(md_file).exists():
        convert_markdown_to_pdf(md_file, pdf_file)
    else:
        print(f"❌ Markdown file {md_file} not found!")



